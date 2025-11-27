<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, model.Result" %>

<%
  List<Result> results = (List<Result>) request.getAttribute("results");
%>

<html>
<head>
  <title>All Results</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-4">

  <h2 class="mb-3">All Student Results</h2>

  <div class="mb-3">
    <a href="ResultServlet?action=addForm" class="btn btn-success">Add Result</a>
    <a href="StudentServlet?action=list" class="btn btn-secondary">Back to Students</a>
    
    <a href="adminindex.jsp" class="btn btn-secondary">Back to Home</a>
  </div>

  <table class="table table-bordered table-striped">
    <thead class="table-dark">
      <tr>
        <th>ID</th>
        <th>Student ID</th>
        <th>Student Name</th>
        <th>Subject</th>
        <th>Marks</th>
        <th>Max Marks</th>
        <th>Exam</th>
        <th>Year</th>
      </tr>
    </thead>

    <tbody>
      <% 
        if (results != null && !results.isEmpty()) {
           for (Result r : results) { 
      %>
        <tr>
          <td><%= r.getId() %></td>
          <td><%= r.getStudentId() %></td>
          <td><%= r.getStudentName() %></td>
          <td><%= r.getSubject() %></td>
          <td><%= r.getMarks() %></td>
          <td><%= r.getMaxMarks() %></td>
          <td><%= r.getExamName() %></td>
          <td><%= r.getYear() %></td>
        </tr>
      <% 
           }
        } else {
      %>
        <tr>
          <td colspan="8" class="text-center text-danger">No Results Found</td>
        </tr>
      <% } %>
    </tbody>

  </table>

</body>
</html>
