package servlets;

import dao.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/listBooks")
public class BookListServlet extends HttpServlet {

    public static class Book {
        public int id;
        public String title;
        public String author;
        public int total;
        public int available;
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Book b = new Book();
                b.id = rs.getInt("id");
                b.title = rs.getString("title");
                b.author = rs.getString("author");
                b.total = rs.getInt("total_copies");
                b.available = rs.getInt("available_copies");
                books.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("books", books);
        request.getRequestDispatcher("listBooks.jsp")
                .forward(request, response);
    }
}
