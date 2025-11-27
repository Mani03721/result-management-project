<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, model.Student" %>
<%
    List<Student> students = (List<Student>) request.getAttribute("students");
%>
<html>
<head>
    <title>College Result Entry</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- External CSS -->
    <link rel="stylesheet" href="college_result.css">

</head>

<body>

    <div class="container mt-5">

        <div class="result-card">

            <div class="header-title">
                COLLEGE RESULT ENTRY (5 SUBJECTS)
            </div>

            <form action="ResultServlet" method="post">

                <!-- Student Section -->
                <h5 class="section-title">Student Information</h5>

                <div class="mb-3">
                    <label class="form-label">Select Student</label>
                    <select name="studentId" class="form-control" required>
                        <option value="">-- Select Student --</option>
                        <% if (students != null) {
                               for (Student s : students) { %>
                            <option value="<%= s.getId() %>">
                                <%= s.getRegNo() %> - <%= s.getFullName() %>
                            </option>
                        <% } } %>
                    </select>
                </div>

                <hr>

                <!-- Exam Section -->
                <h5 class="section-title">Exam Details</h5>

                <div class="mb-3">
                    <label class="form-label">Exam Name</label>
                    <input type="text" name="examName" class="form-control" placeholder="Semester Exam / Internal Test" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Year</label>
                    <input type="number" name="year" class="form-control"
                           value="<%= java.time.Year.now().getValue() %>" required>
                </div>

                <hr>

                <!-- Subject Marks (5 Subjects) -->
                <h5 class="section-title">Enter Marks for 5 Subjects</h5>

                <% for (int i = 1; i <= 5; i++) { %>
                    <div class="subject-box mb-4">

                        <h6 class="subject-title">Subject <%= i %></h6>

                        <div class="mb-2">
                            <label class="form-label">Subject Name</label>
                            <input type="text" name="subject<%= i %>" class="form-control" required>
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-2">
                                <label class="form-label">Marks Obtained</label>
                                <input type="number" name="marks<%= i %>" class="form-control" required>
                            </div>

                            <div class="col-md-6 mb-2">
                                <label class="form-label">Maximum Marks</label>
                                <input type="number" name="maxMarks<%= i %>" value="100" class="form-control" required>
                            </div>
                        </div>

                    </div>
                <% } %>

                <hr>

                <!-- Buttons -->
                <div class="text-center">
                    <button class="btn btn-primary px-4">Save Result</button>
                    <a href="adminindex.jsp" class="btn btn-secondary px-4">Back</a>
                </div>

            </form>

        </div>

    </div>

</body>
</html>
