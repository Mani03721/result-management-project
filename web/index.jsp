<%-- 
    Document   : index
    Created on : Nov 22, 2025, 7:53:39 PM
    Author     : mani
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Result portal</title>
        <link rel="stylesheet" href="index.css">
    </head>
    <body>
        <nav class="navbar">
            <div class="logo">Result portal</div>
            <input type="checkbox" id="menu-toggle">
            <label for="menu-toggle" class="menu-icon">&#9776;</label>
            <ul class="menu">
                <li><a href="index.jsp">Home</a></li>
                <li><a href="student-login.jsp">Student</a></li>
                <li><a href="adminlogin.jsp">Admin</a></li>                
            </ul>            
        </nav><br>
        <div class="container">
            <div class="left">
                <h2>Student Result Management System</h2>
                <p>Our system is built to simplify the way educational institutions handle academic records. With an easy-to-use interface and real-time processing, administrators can manage student information without any hassle. Students can instantly view their results from anywhere, ensuring quick and transparent access to academic performance.</p>

                <ul>
                    <li>Easy student result entry</li>
                    <li>Reduced Paperwork</li>
                    <li>Real-Time Updates</li>
                    <li>Mobile-Friendly Access</li>
                    <li>Fast and secure database operations</li>
                </ul>
            </div>

            <div class="right">
                <div class="slider">
                    <img src="./images/img1.jpg" class="slide active">
                    <img src="./images/img2.jpg" class="slide">
                    <img src="./images/img3.jpeg" class="slide">

                    <button class="prev">&#10094;</button>
                    <button class="next">&#10095;</button>
                </div>
            </div>
        </div>
        <script src="script.js" ></script><br>
        <footer class="footer">
            <p>&copy; 2025 Student Result Management System | All Rights Reserved.</p>
        </footer>
    </body>
</html>
