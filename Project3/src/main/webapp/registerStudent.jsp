<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>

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
            max-width: 500px;
            margin: 60px auto;
            background: #1e293b;
            padding: 30px 30px;
            border-radius: 10px;
            border: 1px solid #334155;
        }

        label {
            font-size: 14px;
            color: #e2e8f0;
            display: block;
            margin-bottom: 6px;
        }

        input[type="text"],
        input[type="email"] {
            width: 100%;
            padding: 10px;
            background: #0f172a;
            border: 1px solid #334155;
            border-radius: 6px;
            color: #e2e8f0;
            font-size: 14px;
            margin-bottom: 18px;
            outline: none;
            transition: 0.2s;
        }

        input:focus {
            border-color: #38bdf8;
        }

        .btn-submit {
            width: 100%;
            padding: 12px;
            background: #38bdf8;
            border: none;
            color: #0f172a;
            font-weight: 600;
            font-size: 15px;
            border-radius: 6px;
            cursor: pointer;
            transition: 0.2s;
        }

        .btn-submit:hover {
            background: #7dd3fc;
            transform: translateY(-2px);
        }

        .msg {
            margin-top: 15px;
            font-size: 14px;
            text-align: center;
            color: #4ade80;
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
    <h2>Student Registration</h2>
</header>

<div class="container">
    <form action="registerStudent" method="post">

        <label>Name</label>
        <input type="text" name="name" required>

        <label>Email</label>
        <input type="email" name="email" required>

        <label>Registration Number</label>
        <input type="text" name="regNo" required>

        <button type="submit" class="btn-submit">Register</button>
    </form>

    <p class="msg">
        <%= request.getAttribute("msg") == null ? "" : request.getAttribute("msg") %>
    </p>

    <a href="index.jsp" class="back-link">Back to Home</a>
</div>

</body>
</html>
