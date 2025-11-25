<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, servlets.BookListServlet.Book" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Catalog</title>

    <!-- Inline CSS -->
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
    </style>
</head>

<body>

<header>
    <h2>Book Catalog</h2>
</header>

<div class="container">

    <table>
        <tr>
            <th>ID</th>
            <th>Title</th>
            <th>Author</th>
            <th>Total Copies</th>
            <th>Available</th>
        </tr>

        <%
            List<Book> books = (List<Book>) request.getAttribute("books");
            if (books != null) {
                for (Book b : books) {
        %>
        <tr>
            <td><%= b.id %></td>
            <td><%= b.title %></td>
            <td><%= b.author %></td>
            <td><%= b.total %></td>
            <td><%= b.available %></td>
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
