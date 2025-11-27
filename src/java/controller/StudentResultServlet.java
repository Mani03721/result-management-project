package controller;

import dao.ResultDAO;
import model.Result;
import model.Student;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/StudentResultServlet")
public class StudentResultServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            // Ensure student is logged in
            HttpSession session = req.getSession(false);
            Student stu = (session != null) ? (Student) session.getAttribute("studentUser") : null;

            if (stu == null) {
                resp.sendRedirect("student-login.jsp");
                return;
            }

            // Fetch results of the logged-in student
            ResultDAO rdao = new ResultDAO();
            List<Result> results = rdao.getByStudentId(stu.getId());

            // Send data to JSP
            req.setAttribute("results", results);
            req.getRequestDispatcher("student-view-results.jsp").forward(req, resp);

        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("error.jsp").forward(req, resp);
        }
    }
}
