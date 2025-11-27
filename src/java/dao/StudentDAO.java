package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentDAO {

    // SAVE (INSERT)
    public void save(Student s) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO student (reg_no, full_name, dob, student_class, email) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, s.getRegNo());
        ps.setString(2, s.getFullName());
        ps.setString(3, s.getDob());
        ps.setString(4, s.getClazz());
        ps.setString(5, s.getEmail());

        ps.executeUpdate();
        con.close();
    }

    // FETCH ALL (you already had this)
    public List<Student> getAll() throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM student";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<Student> list = new ArrayList<>();

        while (rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setRegNo(rs.getString("reg_no"));
            s.setFullName(rs.getString("full_name"));
            s.setDob(String.valueOf(rs.getDate("dob")));
            s.setClazz(rs.getString("student_class"));
            s.setEmail(rs.getString("email"));
            list.add(s);
        }

        con.close();
        return list;
    }

    // FETCH BY ID
    public Student getById(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM student WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        Student s = null;

        if (rs.next()) {
            s = new Student();
            s.setId(rs.getInt("id"));
            s.setRegNo(rs.getString("reg_no"));
            s.setFullName(rs.getString("full_name"));
            s.setDob(String.valueOf(rs.getDate("dob")));
            s.setClazz(rs.getString("student_class"));
            s.setEmail(rs.getString("email"));
        }

        con.close();
        return s;
    }

    // UPDATE
    public void update(Student s) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE student SET reg_no=?, full_name=?, dob=?, student_class=?, email=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, s.getRegNo());
        ps.setString(2, s.getFullName());
        ps.setString(3, s.getDob());
        ps.setString(4, s.getClazz());
        ps.setString(5, s.getEmail());
        ps.setInt(6, s.getId());

        ps.executeUpdate();
        con.close();
    }

    // DELETE
    public void delete(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM student WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }

    // FIXED METHOD — USED BY ResultServlet
    public List<Student> getAllStudents() throws Exception {
        List<Student> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM student";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setRegNo(rs.getString("reg_no"));
            s.setFullName(rs.getString("full_name"));
            s.setDob(String.valueOf(rs.getDate("dob")));
            s.setClazz(rs.getString("student_class"));
            s.setEmail(rs.getString("email"));
            list.add(s);
        }

        con.close();
        return list;
    }

    public Student login(String regNo, String clazz) throws Exception {

    Student s = null;

    Connection con = DBConnection.getConnection();
    String sql = "SELECT * FROM student WHERE reg_no=? AND student_class=?";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setString(1, regNo);
    ps.setString(2, clazz);

    ResultSet rs = ps.executeQuery();

    if (rs.next()) {
        s = new Student();
        s.setId(rs.getInt("id"));
        s.setRegNo(rs.getString("reg_no"));
        s.setFullName(rs.getString("full_name"));
        s.setDob(String.valueOf(rs.getDate("dob")));
        s.setClazz(rs.getString("student_class"));
        s.setEmail(rs.getString("email"));
    }

    rs.close();
    ps.close();
    con.close();

    return s;
}

}
