package com.student.app;

import java.sql.*;
import java.util.*;

public class StudentDAO {

    private Connection conn;

    public StudentDAO() throws Exception {
        conn = DatabaseConnection.getConnection();
    }

    // Add Student
    public void addStudent(int id, String name, String course, String email) throws Exception {
        String query = "INSERT INTO students (id, name, course, email) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setString(3, course);
            pst.setString(4, email);
            pst.executeUpdate();
        }
    }

    // Update Student (including ID)
    public void updateStudentWithId(int oldId, int newId, String name, String course, String email) throws Exception {
        String query = "UPDATE students SET id=?, name=?, course=?, email=? WHERE id=?";
        try (PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setInt(1, newId);
            pst.setString(2, name);
            pst.setString(3, course);
            pst.setString(4, email);
            pst.setInt(5, oldId);
            pst.executeUpdate();
        }
    }

    // Update Student (without changing ID)
    public void updateStudent(int id, String name, String course, String email) throws Exception {
        String query = "UPDATE students SET name=?, course=?, email=? WHERE id=?";
        try (PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, name);
            pst.setString(2, course);
            pst.setString(3, email);
            pst.setInt(4, id);
            pst.executeUpdate();
        }
    }

    // ✅ FIXED deleteStudent() method
public void deleteStudent(int id) throws Exception {
    try {
        conn.setAutoCommit(false); // transaction start

        // 1️⃣ Delete all results linked to the student
        String deleteResults = "DELETE FROM results WHERE student_id = ?";
        try (PreparedStatement ps1 = conn.prepareStatement(deleteResults)) {
            ps1.setInt(1, id);
            ps1.executeUpdate();
        }

        // 2️⃣ Delete the student record
        String deleteStudent = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps2 = conn.prepareStatement(deleteStudent)) {
            ps2.setInt(1, id);
            int rows = ps2.executeUpdate();

            if (rows == 0) {
                throw new Exception("No student found with ID: " + id);
            }
        }

        conn.commit();
    } catch (Exception e) {
        conn.rollback();
        throw e;
    } finally {
        conn.setAutoCommit(true);
    }
}


    // Get All Students (Simple List)
    public List<String> getAllStudents() throws Exception {
        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String row = rs.getInt("id") + " - " +
                             rs.getString("name") + " - " +
                             rs.getString("course") + " - " +
                             rs.getString("email");
                list.add(row);
            }
        }
        return list;
    }

    // Get All Students (Array for JTable)
    public List<String[]> getAllStudentsAsArray() throws Exception {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new String[]{
                    String.valueOf(rs.getInt("id")),
                    rs.getString("name"),
                    rs.getString("course"),
                    rs.getString("email")
                });
            }
        }
        return list;
    }
}
