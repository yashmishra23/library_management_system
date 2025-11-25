package servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/listStudents")
public class ListStudentsServlet extends HttpServlet {

    public static class Student {
        public int id;
        public String name;
        public String email;
        public String regNo;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Student> students = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 👇 use your exact DB name, user, password
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library_db",
                    "root",
                    "admin"
            );

            String sql = "SELECT id, name, email, reg_no FROM students";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student s = new Student();
                s.id = rs.getInt("id");
                s.name = rs.getString("name");
                s.email = rs.getString("email");
                s.regNo = rs.getString("reg_no");
                students.add(s);
            }

            rs.close();
            ps.close();
            con.close();

            System.out.println("Loaded students: " + students.size()); // debug

        } catch (Exception e) {
            e.printStackTrace();
            // to see errors on JSP if something goes wrong
            request.setAttribute("error", e.getMessage());
        }

        request.setAttribute("students", students);
        request.getRequestDispatcher("studentCatalog.jsp").forward(request, response);
    }
}
