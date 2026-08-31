package com.beginner.student;

import java.util.Scanner;

import com.beginner.student.dao.AcademicDAO;
import com.beginner.student.dao.StudentDAO;
import com.beginner.student.model.Student;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        AcademicDAO academicDAO = new AcademicDAO();

        while (true) {

            try {
                System.out.println("\n----- STUDENT MANAGEMENT SYSTEM -----");
                System.out.println("1. Add Student");
                System.out.println("2. List Students");
                System.out.println("3. Update Student Phone");
                System.out.println("4. Delete Student");
                System.out.println("5. List Courses");
                System.out.println("6. Enroll Student");
                System.out.println("7. Mark Attendance");
                System.out.println("8. Enter Marks");
                System.out.println("9. View Results");
                System.out.println("0. Exit");

                System.out.print("Choose: ");
                int choice = Integer.parseInt(input.nextLine());

                if (choice == 0) {
                    System.out.println("Thank you.");
                    break;
                }

                if (choice == 1) {
                    System.out.print("Name: ");
                    String name = input.nextLine();

                    System.out.print("Email: ");
                    String email = input.nextLine();

                    System.out.print("Phone: ");
                    String phone = input.nextLine();

                    Student student =
                        new Student(0, name, email, phone);

                    studentDAO.add(student);
                    System.out.println("Student added.");
                }

                else if (choice == 2) {
                    studentDAO.list();
                }

                else if (choice == 3) {
                    System.out.print("Student ID: ");
                    int id = Integer.parseInt(input.nextLine());

                    System.out.print("New phone: ");
                    String phone = input.nextLine();

                    studentDAO.updatePhone(id, phone);
                }

                else if (choice == 4) {
                    System.out.print("Student ID: ");
                    int id = Integer.parseInt(input.nextLine());

                    studentDAO.delete(id);
                }

                else if (choice == 5) {
                    academicDAO.listCourses();
                }

                else if (choice == 6) {
                    System.out.print("Student ID: ");
                    int studentId = Integer.parseInt(input.nextLine());

                    System.out.print("Course ID: ");
                    int courseId = Integer.parseInt(input.nextLine());

                    academicDAO.enroll(studentId, courseId);
                }

                else if (choice == 7) {
                    System.out.print("Student ID: ");
                    int studentId = Integer.parseInt(input.nextLine());

                    System.out.print("Course ID: ");
                    int courseId = Integer.parseInt(input.nextLine());

                    System.out.print("Present or Absent: ");
                    String status = input.nextLine();

                    academicDAO.attendance(studentId, courseId, status);
                }

                else if (choice == 8) {
                    System.out.print("Student ID: ");
                    int studentId = Integer.parseInt(input.nextLine());

                    System.out.print("Course ID: ");
                    int courseId = Integer.parseInt(input.nextLine());

                    System.out.print("Score: ");
                    double score =
                        Double.parseDouble(input.nextLine());

                    academicDAO.marks(studentId, courseId, score);
                }

                else if (choice == 9) {
                    academicDAO.results();
                }

                else {
                    System.out.println("Please choose 0 to 9 only.");
                }

            } catch (Exception error) {
                System.out.println("Error: " + error.getMessage());
            }
        }

        input.close();
    }
}