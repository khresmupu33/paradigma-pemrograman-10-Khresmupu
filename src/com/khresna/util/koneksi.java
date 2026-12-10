package com.khresna.util;
// khresna 2572032
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    private static final String URL = "jdbc:mysql://localhost:3306/PP_11";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    public static Connection createkoneksi() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
