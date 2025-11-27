<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, model.Result, model.Student" %>

<%
    Student student = (Student) request.getAttribute("student");
    List<Result> results = (List<Result>) request.getAttribute("results");
%>

<html>
<head>
    <title>Student Results (Admin)</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-4">

<h2>Results for <%= student.getFullName() %> (Reg No: <%= student.getRegNo() %>)</h2>

<div class="mb-3">
    <b>Class:</b> <%= student.getClazz() %><br>
    <b>Email:</b> <%= student.getEmail() %>
</div>

<hr>

<table class="table table-bordered table-striped">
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
                    No results found for this student.
                </td>
            </tr>

        <% } %>
    </tbody>
</table>

<!-- 🔥 ADMIN BACK BUTTON -->
<a href="adminindex.jsp" class="btn btn-secondary mt-3">Back to Home</a>

</body>
</html>
