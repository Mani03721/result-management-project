package model;

public class Result {
    private int id;
    private int studentId;
    private String studentName;   // ⭐ NEW FIELD
    private String subject;
    private double marks;
    private double maxMarks;
    private String examName;
    private int year;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }     
    public void setStudentName(String studentName) { this.studentName = studentName; } 

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    public double getMaxMarks() { return maxMarks; }
    public void setMaxMarks(double maxMarks) { this.maxMarks = maxMarks; }

    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
}
