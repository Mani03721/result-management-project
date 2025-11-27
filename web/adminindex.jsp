<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
  <title>Student Result Management</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

  <style>
      body {
          background-image: url(./images/admin.jpeg);
          font-family: 'Segoe UI', sans-serif;
          color: black;
          background-size: cover;
          background-position: center;
      }

      .main-box {
          background: white;
          backdrop-filter: blur(7px);
          padding: 35px;
          border-radius: 12px;
          box-shadow: 0 0 15px rgba(0,0,0,0.2);
          margin-top: 150px;
      }

      h1 {
          font-weight: 700;
          text-shadow: 2px 2px 6px rgba(0,0,0,0.3);
          margin-bottom: 30px;
      }

      .menu-buttons a {
          margin: 10px;
          padding: 12px 25px;
          font-size: 17px;
          border-radius: 10px;
          transition: 0.3s ease;
      }

      .menu-buttons a:hover {
          transform: translateY(-3px);
          box-shadow: 0 6px 12px rgba(0,0,0,0.2);
      }
  </style>

</head>
<body class="container">

<center>
  <div class="main-box col-md-8">
      <h1>Student Result Management</h1>

      <div class="menu-buttons">
        <a href="StudentServlet" class="btn btn-primary">View Students</a>
        <a href="StudentServlet?action=addForm" class="btn btn-success">Add Student</a>
        <a href="ResultServlet" class="btn btn-secondary">All Results</a>
        <a href="ResultServlet?action=addForm" class="btn btn-info">Add Result</a>
        <a href="adminlogin.jsp" class="btn btn-danger">Logout</a>
      </div>
  </div>
</center>

</body>
</html>
