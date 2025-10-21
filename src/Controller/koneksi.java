package Controller; 

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/kakost";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection GetConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(DB_URL, USER, PASS);  
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver tidak ditemukan di library proyek.", e);
        }
    }
}