package com.student.app;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDao {

    public boolean addCourse(String name, String code, String duration, String instructor) {
        boolean isAdded = false;
        String sql = "INSERT INTO courses(name, code, duration, instructor) VALUES(?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, code);
            ps.setString(3, duration);
            ps.setString(4, instructor);

            int rows = ps.executeUpdate();
            isAdded = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return isAdded;
    }

    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Course c = new Course(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("code"),
                    rs.getString("duration"),
                    rs.getString("instructor")
                );
                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
