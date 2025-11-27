<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.Student" %>
<%
  Student s = (Student) request.getAttribute("student");
  boolean edit = s != null;
%>
<html>
<head>
  <title><%= edit ? "Edit Student" : "Add Student" %></title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-4">
  <h2><%= edit ? "Edit Student" : "Add Student" %></h2>
  <form action="registerServlet" method="post" class="mt-3">

    <% if (edit) { %>
      <input type="hidden" name="id" value="<%= s.getId() %>" />
    <% } %>

    <div class="mb-3">
      <label>Register No</label>
      <input class="form-control" name="regNo" required value="<%= edit ? s.getRegNo() : "" %>" />
    </div>

    <div class="mb-3">
      <label>Full Name</label>
      <input class="form-control" name="fullName" required value="<%= edit ? s.getFullName() : "" %>" />
    </div>

    <div class="mb-3">
      <label>DOB</label>
      <input type="date" class="form-control" name="dob" value="<%= edit ? s.getDob() : "" %>" />
    </div>

    <div class="mb-3">
      <label>Class</label>
      <input class="form-control" name="clazz" value="<%= edit ? s.getClazz() : "" %>" />
    </div>

    <div class="mb-3">
      <label>Email</label>
      <input type="email" class="form-control" name="email" value="<%= edit ? s.getEmail() : "" %>" />
    </div>

    <button class="btn btn-primary">Save</button>
    <a href="StudentServlet" class="btn btn-secondary">Back</a>
  </form>
</body>
</html>
