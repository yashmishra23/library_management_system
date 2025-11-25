<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, servlets.ListStudentsServlet.Student" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Catalog</title>

    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
            background: #0f172a;
            color: #e2e8f0;
        }

        header {
            background: #1e293b;
            padding: 18px 40px;
            text-align: center;
            border-bottom: 1px solid #334155;
        }

        header h2 {
            margin: 0;
            font-size: 26px;
            font-weight: 600;
            color: #38bdf8;
        }

        .container {
            max-width: 900px;
            margin: 60px auto;
            background: #1e293b;
            padding: 25px 30px;
            border-radius: 10px;
            border: 1px solid #334155;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
            font-size: 15px;
        }

        th, td {
            padding: 12px 10px;
            text-align: left;
            border-bottom: 1px solid #334155;
        }

        th {
            background: #0f172a;
            font-weight: 600;
            color: #38bdf8;
        }

        tr:hover {
            background: #0f172a;
        }

        .back-link {
            display: block;
            text-align: center;
            margin-top: 25px;
            color: #94a3b8;
            text-decoration: none;
        }

        .back-link:hover {
            color: #e2e8f0;
        }

        .error {
            margin-top: 10px;
            color: #f97373;
            font-size: 14px;
            text-align: center;
        }
    </style>
</head>
<body>

<header>
    <h2>Student Catalog</h2>
</header>

<div class="container">

    <%
        String err = (String) request.getAttribute("error");
        if (err != null) {
    %>
        <div class="error">
            Error loading students: <%= err %>
        </div>
    <%
        }
    %>

    <table>
        <tr>
            <th>Student ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Reg No</th>
        </tr>

        <%
            List<Student> students = (List<Student>) request.getAttribute("students");
            if (students != null) {
                for (Student s : students) {
        %>
        <tr>
            <td><%= s.id %></td>
            <td><%= s.name %></td>
            <td><%= s.email %></td>
            <td><%= s.regNo %></td>
        </tr>
        <%
                }
            }
        %>
    </table>

    <a href="index.jsp" class="back-link">Back to Home</a>

</div>

</body>
</html>
