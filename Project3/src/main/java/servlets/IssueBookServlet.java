package servlets;

import dao.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;

@WebServlet("/issueBook")
public class IssueBookServlet extends HttpServlet {

    private static final int ISSUE_DAYS = 14; // 2 weeks

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int studentId = Integer.parseInt(request.getParameter("studentId"));
        int bookId = Integer.parseInt(request.getParameter("bookId"));

        String message;

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            // 1. check book availability
            int available;
            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT available_copies FROM books WHERE id = ? FOR UPDATE")) {
                ps.setInt(1, bookId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        message = "Book not found.";
                        request.setAttribute("msg", message);
                        con.rollback();
                        request.getRequestDispatcher("issueBook.jsp")
                                .forward(request, response);
                        return;
                    }
                    available = rs.getInt("available_copies");
                }
            }

            // 2. check reservation queue
            Integer firstReservationStudent = null;
            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT student_id FROM reservations " +
                            "WHERE book_id = ? AND status = 'WAITING' " +
                            "ORDER BY created_at ASC LIMIT 1")) {
                ps.setInt(1, bookId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        firstReservationStudent = rs.getInt("student_id");
                    }
                }
            }

            if (firstReservationStudent != null && firstReservationStudent != studentId) {
                message = "Book is reserved. Only first student in queue can issue now.";
                request.setAttribute("msg", message);
                con.rollback();
                request.getRequestDispatcher("issueBook.jsp")
                        .forward(request, response);
                return;
            }

            if (available <= 0) {
                message = "No copies available. Please reserve the book.";
                request.setAttribute("msg", message);
                con.rollback();
                request.getRequestDispatcher("issueBook.jsp")
                        .forward(request, response);
                return;
            }

            // 3. create issue record
            LocalDate today = LocalDate.now();
            LocalDate due = today.plusDays(ISSUE_DAYS);

            try (PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO issues(student_id, book_id, issue_date, due_date) VALUES(?,?,?,?)")) {
                ps.setInt(1, studentId);
                ps.setInt(2, bookId);
                ps.setDate(3, Date.valueOf(today));
                ps.setDate(4, Date.valueOf(due));
                ps.executeUpdate();
            }

            // 4. decrement available copies
            try (PreparedStatement ps = con.prepareStatement(
                    "UPDATE books SET available_copies = available_copies - 1 WHERE id = ?")) {
                ps.setInt(1, bookId);
                ps.executeUpdate();
            }

            // 5. if reservation existed for this student, mark completed
            if (firstReservationStudent != null && firstReservationStudent == studentId) {
                try (PreparedStatement ps = con.prepareStatement(
                        "UPDATE reservations SET status = 'COMPLETED' " +
                                "WHERE book_id = ? AND student_id = ? AND status = 'WAITING'")) {
                    ps.setInt(1, bookId);
                    ps.setInt(2, studentId);
                    ps.executeUpdate();
                }
            }

            con.commit();
            message = "Book issued successfully. Due date is: " + due.toString();

        } catch (Exception e) {
            e.printStackTrace();
            message = "Error: " + e.getMessage();
        }

        request.setAttribute("msg", message);
        request.getRequestDispatcher("issueBook.jsp")
                .forward(request, response);
    }
}
