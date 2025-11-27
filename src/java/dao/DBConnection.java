package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/student_results?useSSL=false";

    private static final String USER = "root";
    private static final String PASS = "root";

    public static Connection getConnection() throws Exception {
        // Correct driver for mysql-connector-java-5.1.23.jar
        Class.forName("com.mysql.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
