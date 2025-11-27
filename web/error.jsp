<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
  <title>Error</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-4">
  <h3 class="text-danger">An error occurred</h3>
  <pre><%= request.getAttribute("error") %></pre>
  <a href="adminindex.jsp" class="btn btn-light">Home</a>
</body>
</html>
