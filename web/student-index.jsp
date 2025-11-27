<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.Student" %>

<%
    Student user = (Student) session.getAttribute("studentUser");

    if (user == null) {
        response.sendRedirect("student-login.jsp");
        return;
    }
%>

<html>
<head>
    <title>Student Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" 
          rel="stylesheet">
</head>

<body style="
    margin: 0;
    padding: 0;
    height: 90vh;
    display: flex;
    justify-content: center;
    align-items: center;
    background-image: url(./images/dashboard.jpg);
    background-size: cover;
">

    <div style="
         width: 500px;
         border-radius: 12px;
         padding: 25px;
         background: white;
         box-shadow: 0px 0px 15px rgba(0,0,0,0.2);
    ">
        <h2>Welcome, <%= user.getFullName() %>!</h2>

        <p><b>Reg No:</b> <%= user.getRegNo() %></p>
        <p><b>Class:</b> <%= user.getClazz() %></p>
        <p><b>E-mail:</b> <%= user.getEmail() %></p>

        <div class="mt-3">
            <a href="StudentResultServlet" class="btn btn-primary">View My Results</a>
            <a href="StudentLogout" class="btn btn-danger">Logout</a>
        </div>
    </div>

</body>
</html>
