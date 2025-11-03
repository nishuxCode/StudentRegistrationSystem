package com.student.app;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    // ===== ADD ADMIN with optional ID =====
    public void addAdmin(int id, String name, String email, String password,
                         String role, String status, String phone, String gender,
                         String dob, String department) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("⚠️ Name cannot be empty!");
            return;
        }
        if (email == null || email.trim().isEmpty()) {
            System.out.println("⚠️ Email cannot be empty!");
            return;
        }
        if (password == null || password.trim().length() < 6) {
            System.out.println("⚠️ Password must be at least 6 characters!");
            return;
        }

        String sql;
        boolean useId = id > 0;

        if (useId) {
            sql = "INSERT INTO admins (id, name, email, password, role, status, phone_number, gender, date_of_birth, department, created_at, updated_at) " +
                  "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)";
        } else {
            sql = "INSERT INTO admins (name, email, password, role, status, phone_number, gender, date_of_birth, department, created_at, updated_at) " +
                  "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)";
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            int idx = 1;
            if (useId) ps.setInt(idx++, id);

            ps.setString(idx++, name.trim());
            ps.setString(idx++, email.trim());
            ps.setString(idx++, password.trim());
            ps.setString(idx++, role);
            ps.setString(idx++, status);
            ps.setString(idx++, phone);
            ps.setString(idx++, gender);
            ps.setString(idx++, (dob == null || dob.isEmpty()) ? null : dob);
            ps.setString(idx++, department);

            ps.executeUpdate();
            System.out.println("✅ Admin Added Successfully!");

        } catch (SQLException e) {
            System.err.println("❌ SQL Error: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ===== ADD ADMIN without ID =====
    public void addAdmin(String name, String email, String password,
                         String role, String status, String phone, String gender,
                         String dob, String department) {
        addAdmin(0, name, email, password, role, status, phone, gender, dob, department);
    }

    // ===== GET ALL ADMINS =====
    public List<String> getAllAdmins() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT id, name, email, password, role, status, phone_number, gender, date_of_birth, department, created_at, updated_at, last_login FROM admins ORDER BY id ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String password = rs.getString("password");
                String role = rs.getString("role");
                String status = rs.getString("status");
                String phone = rs.getString("phone_number");
                String gender = rs.getString("gender");
                String dob = rs.getString("date_of_birth");
                String dept = rs.getString("department");
                Timestamp created = rs.getTimestamp("created_at");
                Timestamp updated = rs.getTimestamp("updated_at");
                Timestamp lastLogin = rs.getTimestamp("last_login");

                String row = id + "," + name + "," + email + "," + password + "," +
                             role + "," + status + "," + phone + "," + gender + "," +
                             dob + "," + dept + "," + created + "," + updated + "," +
                             lastLogin;
                list.add(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ===== UPDATE ADMIN (without changing ID) =====
    public void updateAdmin(int id, String name, String email, String password,
                            String role, String status, String phone, String gender,
                            String dob, String department) {

        String sql = "UPDATE admins SET name=?, email=?, password=?, role=?, status=?, " +
                     "phone_number=?, gender=?, date_of_birth=?, department=?, updated_at=CURRENT_TIMESTAMP " +
                     "WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name.trim());
            ps.setString(2, email.trim());
            ps.setString(3, password.trim());
            ps.setString(4, role);
            ps.setString(5, status);
            ps.setString(6, phone);
            ps.setString(7, gender);
            ps.setString(8, (dob == null || dob.isEmpty()) ? null : dob);
            ps.setString(9, department);
            ps.setInt(10, id);

            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Admin Updated Successfully!");
            else System.out.println("⚠️ No Admin found with ID: " + id);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== UPDATE ADMIN WITH OLD ID AND NEW ID =====
    public void updateAdminWithNewId(int oldId, int newId, String name, String email, String password,
                                     String role, String status, String phone, String gender,
                                     String dob, String department) {

        String sql = "UPDATE admins SET id=?, name=?, email=?, password=?, role=?, status=?, " +
                     "phone_number=?, gender=?, date_of_birth=?, department=?, updated_at=CURRENT_TIMESTAMP " +
                     "WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, newId);
            ps.setString(2, name.trim());
            ps.setString(3, email.trim());
            ps.setString(4, password.trim());
            ps.setString(5, role);
            ps.setString(6, status);
            ps.setString(7, phone);
            ps.setString(8, gender);
            ps.setString(9, (dob == null || dob.isEmpty()) ? null : dob);
            ps.setString(10, department);
            ps.setInt(11, oldId);

            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Admin Updated Successfully with new ID!");
            else System.out.println("⚠️ No Admin found with ID: " + oldId);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== DELETE ADMIN =====
    public void deleteAdmin(int id) {
        String sql = "DELETE FROM admins WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Admin Deleted Successfully!");
            else System.out.println("⚠️ No Admin found with ID: " + id);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== VALIDATE LOGIN =====
    public boolean validateAdmin(String email, String password) {
        String sql = "SELECT * FROM admins WHERE email=? AND password=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email.trim());
            ps.setString(2, password.trim());
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ===== UPDATE LAST LOGIN =====
    public void updateLastLogin(int id) {
        String sql = "UPDATE admins SET last_login=CURRENT_TIMESTAMP WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
