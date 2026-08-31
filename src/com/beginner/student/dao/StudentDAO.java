package com.beginner.student.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.beginner.student.model.Student;
import com.beginner.student.util.DBConnection;

public class StudentDAO {

    public void add(Student student) throws SQLException {

        String sql = "INSERT INTO students(name, email, phone) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, student.name);
            statement.setString(2, student.email);
            statement.setString(3, student.phone);

            statement.executeUpdate();
        }
    }

    public void list() throws SQLException {

        String sql = "SELECT * FROM students";

        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            System.out.println("ID | Name | Email | Phone");

            while (result.next()) {
                System.out.println(
                    result.getInt("student_id") + " | " +
                    result.getString("name") + " | " +
                    result.getString("email") + " | " +
                    result.getString("phone")
                );
            }
        }
    }

    public void updatePhone(int studentId, String phone)
            throws SQLException {

        String sql =
            "UPDATE students SET phone = ? WHERE student_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, phone);
            statement.setInt(2, studentId);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated.");
            } else {
                System.out.println("Student ID not found.");
            }
        }
    }

    public void delete(int studentId) throws SQLException {

        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted.");
            } else {
                System.out.println("Student ID not found.");
            }
        }
    }
}