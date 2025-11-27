package dao;

import model.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ResultDAO {

    // Save one result row
    public void save(Result r) throws Exception {
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            String sql = "INSERT INTO result(student_id, student_name, subject, marks, max_marks, exam_name, year) VALUES(?,?,?,?,?,?,?)";
            ps = con.prepareStatement(sql);

            ps.setInt(1, r.getStudentId());
            ps.setString(2, r.getStudentName());
            ps.setString(3, r.getSubject());
            ps.setDouble(4, r.getMarks());
            ps.setDouble(5, r.getMaxMarks());
            ps.setString(6, r.getExamName());
            ps.setInt(7, r.getYear());

            ps.executeUpdate();

        } finally {
            if (ps != null) try { ps.close(); } catch (Exception ignored) {}
            if (con != null) try { con.close(); } catch (Exception ignored) {}
        }
    }

    // Fetch results by student ID
    public List<Result> getByStudentId(int studentId) throws Exception {
        List<Result> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            String sql = "SELECT id, student_id, student_name, subject, marks, max_marks, exam_name, year FROM result WHERE student_id=?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            rs = ps.executeQuery();

            while (rs.next()) {
                Result r = new Result();

                r.setId(rs.getInt("id"));
                r.setStudentId(rs.getInt("student_id"));
                r.setStudentName(rs.getString("student_name"));
                r.setSubject(rs.getString("subject"));
                r.setMarks(rs.getDouble("marks"));
                r.setMaxMarks(rs.getDouble("max_marks"));
                r.setExamName(rs.getString("exam_name"));
                r.setYear(rs.getInt("year"));

                list.add(r);
            }

        } finally {
            if (rs != null) try { rs.close(); } catch (Exception ignored) {}
            if (ps != null) try { ps.close(); } catch (Exception ignored) {}
            if (con != null) try { con.close(); } catch (Exception ignored) {}
        }

        return list;
    }

    // NEW METHOD — REQUIRED FOR VIEWING RESULTS
    public List<Result> getAllResults() throws Exception {
        List<Result> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            String sql = "SELECT * FROM result ORDER BY id DESC";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Result r = new Result();

                r.setId(rs.getInt("id"));
                r.setStudentId(rs.getInt("student_id"));
                r.setStudentName(rs.getString("student_name"));
                r.setSubject(rs.getString("subject"));
                r.setMarks(rs.getDouble("marks"));
                r.setMaxMarks(rs.getDouble("max_marks"));
                r.setExamName(rs.getString("exam_name"));
                r.setYear(rs.getInt("year"));

                list.add(r);
            }

        } finally {
            if (rs != null) try { rs.close(); } catch (Exception ignored) {}
            if (ps != null) try { ps.close(); } catch (Exception ignored) {}
            if (con != null) try { con.close(); } catch (Exception ignored) {}
        }

        return list;
    }

    // Delete result
    public void delete(int id) throws Exception {
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            String sql = "DELETE FROM result WHERE id=?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

        } finally {
            if (ps != null) try { ps.close(); } catch (Exception ignored) {}
            if (con != null) try { con.close(); } catch (Exception ignored) {}
        }
    }
}
