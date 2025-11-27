package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "AdminLoginServlet", urlPatterns = {"/AdminLoginServlet"})
public class AdminLoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // CHECK login
        if (username.equals("admin") && password.equals("admin")) {
            // SUCCESS → redirect to admin dashboard
            response.sendRedirect("adminindex.jsp");
        } else {
            // FAILED → send back to login page with error message
            request.setAttribute("error", "Invalid Username or Password!");
            request.getRequestDispatcher("adminlogin.jsp").forward(request, response);
        }
    }
}
