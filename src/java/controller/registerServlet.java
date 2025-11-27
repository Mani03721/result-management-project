package controller;

import dao.StudentDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Student;

@WebServlet("/registerServlet")
public class registerServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Student s = new Student();
            s.setRegNo(req.getParameter("regNo"));
            s.setFullName(req.getParameter("fullName"));
            s.setDob(req.getParameter("dob"));
            s.setClazz(req.getParameter("clazz"));
            s.setEmail(req.getParameter("email"));

            dao.save(s);

            resp.getWriter().println("<script>");
            resp.getWriter().println("alert('Registration Successful! Please Login');");
            resp.getWriter().println("window.location='student-login.jsp';");
            resp.getWriter().println("</script>");

        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("error.jsp").forward(req, resp);
        }
    }
}
