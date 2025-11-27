<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, model.Result, model.Student" %>

<%
    Student stu = (Student) session.getAttribute("studentUser");

    if (stu == null) {
        response.sendRedirect("student-login.jsp");
        return;
    }

    List<Result> results = (List<Result>) request.getAttribute("results");
%>

<html>
<head>
    <title>My Result</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-4">

<h2 class="mb-3">My Result</h2>

<div class="mb-2">
    <strong>Name:</strong> <%= stu.getFullName() %><br>
    <strong>Reg No:</strong> <%= stu.getRegNo() %><br>
    <strong>Class:</strong> <%= stu.getClazz() %>
</div>

<hr>

<table class="table table-bordered table-striped mt-3">
    <thead class="table-dark">
        <tr>
            <th>Subject</th>
            <th>Marks</th>
            <th>Max Marks</th>
            <th>Exam</th>
            <th>Year</th>
        </tr>
    </thead>

    <tbody>
        <% if (results != null && !results.isEmpty()) {
               for (Result r : results) { %>
            <tr>
                <td><%= r.getSubject() %></td>
                <td><%= r.getMarks() %></td>
                <td><%= r.getMaxMarks() %></td>
                <td><%= r.getExamName() %></td>
                <td><%= r.getYear() %></td>
            </tr>
        <% } 
           } else { %>
            <tr>
                <td colspan="5" class="text-center text-danger">
                    No results found.
                </td>
            </tr>
        <% } %>
    </tbody>
</table>

<!-- 🔥 STUDENT BACK BUTTON -->
<a href="student-index.jsp" class="btn btn-secondary mt-3">Back</a>

</body>
</html>
