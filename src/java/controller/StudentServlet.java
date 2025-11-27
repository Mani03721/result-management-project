package controller;

import dao.StudentDAO;
import dao.ResultDAO;
import model.Student;
import model.Result;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.IOException;
import java.util.List;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    private StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String action = req.getParameter("action");
            if (action == null) action = "list";

            switch (action) {

                // ADMIN — ADD NEW STUDENT
                case "addForm":
                    req.getRequestDispatcher("add-student.jsp").forward(req, resp);
                    break;

                // ADMIN — EDIT STUDENT
                case "edit":
                    int id = Integer.parseInt(req.getParameter("id"));
                    Student s = dao.getById(id);
                    req.setAttribute("student", s);
                    req.getRequestDispatcher("add-student.jsp").forward(req, resp);
                    break;

                // ADMIN — DELETE STUDENT
                case "delete":
                    dao.delete(Integer.parseInt(req.getParameter("id")));
                    resp.sendRedirect("StudentServlet");
                    break;

                // ADMIN — VIEW RESULTS OF ONE STUDENT
                case "viewResults":
                    int sid = Integer.parseInt(req.getParameter("id"));
                    Student stu = dao.getById(sid);

                    ResultDAO rdao = new ResultDAO();
                    List<Result> results = rdao.getByStudentId(sid);

                    req.setAttribute("student", stu);
                    req.setAttribute("results", results);

                    // ⭐ SEND TO ADMIN RESULT PAGE (NOT student page)
                    req.getRequestDispatcher("view-student-results.jsp").forward(req, resp);
                    break;

                // ADMIN — DEFAULT LIST VIEW
                default:
                    List<Student> list = dao.getAll();
                    req.setAttribute("students", list);
                    req.getRequestDispatcher("view-students.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("error.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String id = req.getParameter("id");

            Student s = new Student();
            s.setRegNo(req.getParameter("regNo"));
            s.setFullName(req.getParameter("fullName"));
            s.setDob(req.getParameter("dob"));
            s.setClazz(req.getParameter("clazz"));
            s.setEmail(req.getParameter("email"));

            if (id == null || id.isEmpty()) {
                dao.save(s);   // ADD
            } else {
                s.setId(Integer.parseInt(id));
                dao.update(s); // UPDATE
            }

            resp.sendRedirect("StudentServlet"); // back to student list

        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("error.jsp").forward(req, resp);
        }
    }
}
