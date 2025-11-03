package com.student.app;

import java.sql.*;
import java.util.*;

public class AttendanceDAO {

    private Connection getConnection() throws Exception {
        return DatabaseConnection.getConnection();
    }

    // 1️⃣ Save attendance record for today
    public void saveAttendance(String studentId, String name, String course, boolean present) throws Exception {
        String sql = "INSERT INTO attendance (student_id, student_name, course, date, present) VALUES (?, ?, ?, CURDATE(), ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentId);
            ps.setString(2, name);
            ps.setString(3, course);
            ps.setBoolean(4, present);
            ps.executeUpdate();
        }
    }

    // 2️⃣ Fetch today's attendance
    public List<Map<String, Object>> getTodayAttendance() throws Exception {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT student_id, student_name, course, present FROM attendance WHERE date = CURDATE()";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("id", rs.getString("student_id"));
                row.put("name", rs.getString("student_name"));
                row.put("course", rs.getString("course"));
                row.put("present", rs.getBoolean("present"));
                list.add(row);
            }
        }
        return list;
    }

    // 3️⃣ Fetch attendance by any specific date
    public List<Map<String, Object>> getAttendanceByDate(java.util.Date utilDate) throws Exception {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT student_id, student_name, course, present FROM attendance WHERE date = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Convert java.util.Date to java.sql.Date
            java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
            ps.setDate(1, sqlDate);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> row = new HashMap<>();
                    row.put("id", rs.getString("student_id"));
                    row.put("name", rs.getString("student_name"));
                    row.put("course", rs.getString("course"));
                    row.put("present", rs.getBoolean("present"));
                    list.add(row);
                }
            }
        }
        return list;
    }

    // 4️⃣ Update attendance for a student on a specific date
    public boolean updateAttendance(String studentId, java.util.Date utilDate, boolean present) throws Exception {
        String sql = "UPDATE attendance SET present = ? WHERE student_id = ? AND date = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, present);
            ps.setString(2, studentId);
            ps.setDate(3, new java.sql.Date(utilDate.getTime())); // convert here

            int rows = ps.executeUpdate();
            return rows > 0;
        }
    }

    // 5️⃣ Delete attendance for a student on a specific date
    public boolean deleteAttendance(String studentId, java.util.Date utilDate) throws Exception {
        String sql = "DELETE FROM attendance WHERE student_id = ? AND date = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentId);
            ps.setDate(2, new java.sql.Date(utilDate.getTime())); // convert here

            int rows = ps.executeUpdate();
            return rows > 0;
        }
    }

    // 6️⃣ Delete all attendance records for a student (optional)
    public boolean deleteAllAttendanceForStudent(String studentId) throws Exception {
        String sql = "DELETE FROM attendance WHERE student_id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentId);
            int rows = ps.executeUpdate();
            return rows > 0;
        }
    }
}
