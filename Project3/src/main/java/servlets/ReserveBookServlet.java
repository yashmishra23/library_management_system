package servlets;

import dao.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/reserveBook")
public class ReserveBookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int studentId = Integer.parseInt(request.getParameter("studentId"));
        int bookId = Integer.parseInt(request.getParameter("bookId"));

        String message;

        try (Connection con = DBConnection.getConnection()) {

            // check if already reserved
            String checkSql = "SELECT id FROM reservations " +
                    "WHERE student_id = ? AND book_id = ? AND status = 'WAITING'";
            try (PreparedStatement ps = con.prepareStatement(checkSql)) {
                ps.setInt(1, studentId);
                ps.setInt(2, bookId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        message = "You are already in the reservation queue for this book.";
                        request.setAttribute("msg", message);
                        request.getRequestDispatcher("reserveBook.jsp")
                                .forward(request, response);
                        return;
                    }
                }
            }

            String sql = "INSERT INTO reservations(student_id, book_id) VALUES(?,?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, studentId);
                ps.setInt(2, bookId);
                ps.executeUpdate();
            }

            message = "Reservation added. You are in the queue for this book.";

        } catch (Exception e) {
            e.printStackTrace();
            message = "Error: " + e.getMessage();
        }

        request.setAttribute("msg", message);
        request.getRequestDispatcher("reserveBook.jsp")
                .forward(request, response);
    }
}
