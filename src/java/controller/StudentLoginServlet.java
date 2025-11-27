package controller;

import dao.StudentDAO;
import model.Student;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/StudentLoginServlet")
public class StudentLoginServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String regNo = req.getParameter("regNo");
        String clazz = req.getParameter("clazz");

        try {
            Student s = dao.login(regNo, clazz);  // validate with regNo + class

            if (s != null) {
                HttpSession session = req.getSession();

                // ⭐ STORE FULL STUDENT OBJECT IN SESSION
                session.setAttribute("studentUser", s);

                resp.sendRedirect("student-index.jsp");
            } else {
                resp.getWriter().println("<script>alert('Invalid Register No or Class');"
                        + "window.location='student-login.jsp';</script>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
