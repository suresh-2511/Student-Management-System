package com.beginner.student.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

import com.beginner.student.util.DBConnection;

public class AcademicDAO {

    public void listCourses() throws SQLException {

        String sql = "SELECT * FROM courses";

        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            System.out.println("ID | Course | Trainer");

            while (result.next()) {
                System.out.println(
                    result.getInt("course_id") + " | " +
                    result.getString("course_name") + " | " +
                    result.getString("trainer_name")
                );
            }
        }
    }

    public void enroll(int studentId, int courseId)
            throws SQLException {

        String sql =
            "INSERT INTO enrollments(student_id, course_id, enrolled_on) " +
            "VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);
            statement.setInt(2, courseId);
            statement.setDate(3, Date.valueOf(LocalDate.now()));

            statement.executeUpdate();

            System.out.println("Enrollment saved.");
        }
    }

    public void attendance(int studentId, int courseId, String status)
            throws SQLException {

        String sql =
            "INSERT INTO attendance(student_id, course_id, attendance_date, status) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);
            statement.setInt(2, courseId);
            statement.setDate(3, Date.valueOf(LocalDate.now()));
            statement.setString(4, status);

            statement.executeUpdate();

            System.out.println("Attendance saved.");
        }
    }

    public void marks(int studentId, int courseId, double score)
            throws SQLException {

        String sql =
            "INSERT INTO marks(student_id, course_id, score) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);
            statement.setInt(2, courseId);
            statement.setDouble(3, score);

            statement.executeUpdate();

            System.out.println("Marks saved.");
        }
    }

    public void results() throws SQLException {

        String sql =
            "SELECT s.name, c.course_name, m.score, " +
            "CASE WHEN m.score >= 50 THEN 'PASS' ELSE 'FAIL' END AS result " +
            "FROM marks m " +
            "JOIN students s ON s.student_id = m.student_id " +
            "JOIN courses c ON c.course_id = m.course_id";

        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            System.out.println("Student | Course | Score | Result");

            while (result.next()) {
                System.out.println(
                    result.getString("name") + " | " +
                    result.getString("course_name") + " | " +
                    result.getDouble("score") + " | " +
                    result.getString("result")
                );
            }
        }
    }
}