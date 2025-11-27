<%@ page contentType="text/html;charset=UTF-8" %>
<html>
    <head>
        <title>Student Login</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>

    <body style="
    background-image: url(./images/log.jpg);
          background-position: center; 
          background-size: cover;
          " class="container mt-5">
        <div style="background:white; width:500px; margin: 10px auto; border-radius:12px; padding:20px;">

            <h3 class="text-center mb-4">Student Login</h3>

            <form action="StudentLoginServlet" method="post" class="mx-auto" style="max-width: 400px;">

                <div class="mb-3">
                    <label class="form-label">Register Number</label>
                    <input type="text" name="regNo" required class="form-control">
                </div>

                <div class="mb-3">
                    <label class="form-label">Class</label>
                    <input type="text" name="clazz" required class="form-control">
                </div>

                <button class="btn btn-primary w-100">Login</button>

                <a href="student-reg.jsp" class="btn btn-success w-100 mt-2">Sign Up</a>

                <div class="text-center mt-3">
                    <a href="index.html">Home</a>
                </div>

            </form>
        </div>
    </body>
</html>
