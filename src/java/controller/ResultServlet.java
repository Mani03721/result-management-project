package controller;

import dao.ResultDAO;
import dao.StudentDAO;
import model.Result;
import model.Student;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

@WebServlet("/ResultServlet")
public class ResultServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String action = req.getParameter("action");

            if (action == null) action = "view";

            switch (action) {

                case "addForm":
                    StudentDAO studentDAO = new StudentDAO();
                    List<Student> students = studentDAO.getAllStudents();
                    req.setAttribute("students", students);

                    req.getRequestDispatcher("add-result.jsp").forward(req, resp);
                    break;

                case "view":
                default:
                    ResultDAO resultDAO = new ResultDAO();
                    List<Result> results = resultDAO.getAllResults();

                    req.setAttribute("results", results);
                    req.getRequestDispatcher("view-results.jsp").forward(req, resp);
                    break;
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
            req.setCharacterEncoding("UTF-8");

            ResultDAO dao = new ResultDAO();
            StudentDAO studentDAO = new StudentDAO();

            int studentId = Integer.parseInt(req.getParameter("studentId"));
            String examName = req.getParameter("examName");
            int year = Integer.parseInt(req.getParameter("year"));

            // ⭐ Fetch student for name
            Student stu = studentDAO.getById(studentId);

            for (int i = 1; i <= 5; i++) {

                String subject = req.getParameter("subject" + i);
                String marksStr = req.getParameter("marks" + i);
                String maxMarksStr = req.getParameter("maxMarks" + i);

                if (subject == null || subject.trim().isEmpty()) continue;

                double marks = (marksStr != null && !marksStr.isEmpty())
                        ? Double.parseDouble(marksStr)
                        : 0;

                double maxMarks = (maxMarksStr != null && !maxMarksStr.isEmpty())
                        ? Double.parseDouble(maxMarksStr)
                        : 0;

                Result r = new Result();
                r.setStudentId(studentId);
                r.setStudentName(stu.getFullName());   // ⭐ FIXED → Name Will Now Show
                r.setExamName(examName);
                r.setYear(year);
                r.setSubject(subject.trim());
                r.setMarks(marks);
                r.setMaxMarks(maxMarks);

                dao.save(r);
            }

            resp.sendRedirect("ResultServlet?action=view");

        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("error.jsp").forward(req, resp);
        }
    }
}
