<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, model.Student" %>
<%
    List<Student> students = (List<Student>) request.getAttribute("students");
%>
<html>
    <head>
        <title>Students</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="container mt-4">
        <h2>Students</h2>

        <div class="mb-3">
            <a href="StudentServlet?action=addForm" class="btn btn-success">Add Student</a>
            <a href="adminindex.jsp" class="btn btn-light">Home</a>
        </div>

        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Reg No</th>
                    <th>Full Name</th>
                    <th>Class</th>
                    <th>Email</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <%
          if (students != null) {
              for (Student s : students) {%>
                <tr>
                    <td><%= s.getId()%></td>
                    <td><%= s.getRegNo()%></td>
                    <td><%= s.getFullName()%></td>
                    <td><%= s.getClazz()%></td>
                    <td><%= s.getEmail()%></td>
                    <td>
                        <a class="btn btn-sm btn-primary" 
                           href="StudentServlet?action=edit&id=<%= s.getId()%>">Edit</a>

                        <a class="btn btn-sm btn-danger" 
                           href="StudentServlet?action=delete&id=<%= s.getId()%>" 
                           onclick="return confirm('Delete?')">Delete</a>

                        <a class="btn btn-sm btn-info" 
                           href="StudentServlet?action=viewResults&id=<%= s.getId()%>">Results</a>

                </tr>
                <%   }
          }%>
            </tbody>
        </table>
    </body>
</html>
