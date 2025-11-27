<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
    <link rel="stylesheet" href="adminlogin.css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>

<body>

<div class="login-box">
    <h2>Admin Login</h2>

    <form action="AdminLoginServlet" method="post">

        <div class="input-group">
            <label>Username</label>
            <input type="text" name="username" placeholder="Enter admin username" required>
        </div>

        <div class="input-group">
            <label>Password</label>
            <input type="password" name="password" placeholder="Enter admin password" required>
        </div>

        <button type="submit" class="btn-login">Login</button>
    </form>

    <div class="back-link">
        <a href="index.html">← Back to Home</a>
    </div>

</div>

</body>
</html>
