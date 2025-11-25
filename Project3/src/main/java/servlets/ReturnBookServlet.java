package servlets;

import dao.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@WebServlet("/returnBook")
public class ReturnBookServlet extends HttpServlet {

    private static final double FINE_PER_DAY = 5.0;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int studentId = Integer.parseInt(request.getParameter("studentId"));
        int bookId = Integer.parseInt(request.getParameter("bookId"));

        String message;

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            // 1. find active issue record
            int issueId = -1;
            Date dueDateSql = null;

            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT id, due_date FROM issues " +
                            "WHERE student_id = ? AND book_id = ? AND return_date IS NULL")) {
                ps.setInt(1, studentId);
                ps.setInt(2, bookId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        message = "No active issue record found for this student and book.";
                        request.setAttribute("msg", message);
                        con.rollback();
                        request.getRequestDispatcher("returnBook.jsp")
                                .forward(request, response);
                        return;
                    }
                    issueId = rs.getInt("id");
                    dueDateSql = rs.getDate("due_date");
                }
            }

            LocalDate dueDate = dueDateSql.toLocalDate();
            LocalDate today = LocalDate.now();
            long daysLate = ChronoUnit.DAYS.between(dueDate, today);
            if (daysLate < 0) daysLate = 0;
            double fine = daysLate * FINE_PER_DAY;

            // 2. update issue record
            try (PreparedStatement ps = con.prepareStatement(
                    "UPDATE issues SET return_date = ?, fine = ? WHERE id = ?")) {
                ps.setDate(1, Date.valueOf(today));
                ps.setDouble(2, fine);
                ps.setInt(3, issueId);
                ps.executeUpdate();
            }

            // 3. increment available copies
            try (PreparedStatement ps = con.prepareStatement(
                    "UPDATE books SET available_copies = available_copies + 1 WHERE id = ?")) {
                ps.setInt(1, bookId);
                ps.executeUpdate();
            }

            // 4. check reservation queue and "notify" first student
            Integer nextStudent = null;
            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT id, student_id FROM reservations " +
                            "WHERE book_id = ? AND status = 'WAITING' " +
                            "ORDER BY created_at ASC LIMIT 1")) {
                ps.setInt(1, bookId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        nextStudent = rs.getInt("student_id");
                        int reservationId = rs.getInt("id");

                        try (PreparedStatement ps2 = con.prepareStatement(
                                "UPDATE reservations SET status = 'NOTIFIED' WHERE id = ?")) {
                            ps2.setInt(1, reservationId);
                            ps2.executeUpdate();
                        }
                    }
                }
            }

            con.commit();

            message = "Book returned successfully. Fine: Rs. " + fine;
            if (nextStudent != null) {
                message += ". Next student in reservation queue (ID: " + nextStudent +
                        ") has been notified.";
            }

        } catch (Exception e) {
            e.printStackTrace();
            message = "Error: " + e.getMessage();
        }

        request.setAttribute("msg", message);
        request.getRequestDispatcher("returnBook.jsp")
                .forward(request, response);
    }
}
