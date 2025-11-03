package com.student.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // 🔹 Database Configuration (change as per your setup)
    private static final String URL = "jdbc:mysql://localhost:3306/studentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";       // ✅ Your MySQL username
    private static final String PASSWORD = "Nishu@124";   // ✅ Your MySQL password

    // 🔹 Method to get Connection
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load MySQL Driver (optional in modern Java but safe to include)
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish connection
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Database Connected Successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL JDBC Driver not found! Add mysql-connector-j.jar in classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ Database Connection Failed!");
            e.printStackTrace();
        }
        return conn;
    }
}
