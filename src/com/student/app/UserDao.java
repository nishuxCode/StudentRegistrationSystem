package com.student.app;

import java.sql.*;
import javax.swing.JOptionPane;

public class UserDao {

    // ===== Register User =====
    public boolean registerUser(String name, String email, String password, String course) {
        email = email.trim().toLowerCase(); // consistent
        password = password.trim();

        try (Connection con = DatabaseConnection.getConnection()) {
            // Ensure email is unique
            String checkSql = "SELECT * FROM students WHERE email = ?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, email);
            ResultSet rs = checkPs.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "⚠️ Email already registered!");
                return false;
            }

            String sql = "INSERT INTO students(name, email, password, course) VALUES(?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name.trim());
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, course.trim());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ===== Validate Login =====
    public boolean validateLogin(String email, String password) {
        email = email.trim().toLowerCase();
        password = password.trim();

        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM students WHERE email = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ===== Reset Password =====
    public boolean resetPassword(String email, String newPassword) {
        email = email.trim().toLowerCase();
        newPassword = newPassword.trim();

        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "UPDATE students SET password = ? WHERE email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newPassword);
            ps.setString(2, email);

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
