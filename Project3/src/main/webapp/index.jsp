<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Library Management System</title>

    <!-- Inline CSS for this page -->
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
            padding: 20px 40px;
            text-align: center;
            border-bottom: 1px solid #334155;
        }

        header h1 {
            margin: 0;
            font-size: 28px;
            font-weight: 600;
            color: #38bdf8;
        }

        .container {
            max-width: 700px;
            margin: 50px auto;
            padding: 0 20px;
            text-align: center;
        }

        ul {
            list-style: none;
            padding: 0;
            margin-top: 30px;
            display: grid;
            gap: 15px;
        }

        li a {
            display: block;
            padding: 14px 20px;
            background: #1e293b;
            color: #e2e8f0;
            text-decoration: none;
            border-radius: 8px;
            font-size: 16px;
            border: 1px solid #334155;
            transition: 0.2s;
        }

        li a:hover {
            background: #38bdf8;
            color: #0f172a;
            transform: translateY(-3px);
        }

        footer {
            margin-top: 60px;
            padding: 15px;
            text-align: center;
            font-size: 12px;
            color: #94a3b8;
            border-top: 1px solid #334155;
        }
    </style>
</head>

<body>

<header>
    <h1>Library Management System</h1>
</header>

<div class="container">
    <ul>
        <li><a href="registerStudent.jsp">Register Student</a></li>
        <li><a href="addBook.jsp">Add Book</a></li>
        <li><a href="listBooks">View Book Catalog</a></li>
        <li><a href="issueBook.jsp">Issue Book</a></li>
        <li><a href="returnBook.jsp">Return Book</a></li>
        <li><a href="reserveBook.jsp">Reserve Book</a></li>
        <li><a href="listStudents">View Student Catalog</a></li>

    </ul>
</div>

<footer>
    © Academic Project · JSP | JDBC | MySQL
</footer>

</body>
</html>
