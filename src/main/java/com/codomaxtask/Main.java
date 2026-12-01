package com.codomaxtask;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("   JAVA + MYSQL STUDENT MANAGEMENT");
        System.out.println("======================================");

        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> addStudent();
                    case "2" -> viewStudents();
                    case "3" -> searchStudent();
                    case "4" -> updateStudent();
                    case "5" -> deleteStudent();
                    case "6" -> {
                        System.out.println("Thank you!");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    private static void addStudent() throws SQLException {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter department: ");
        String department = scanner.nextLine();
        System.out.print("Enter year: ");
        int year = Integer.parseInt(scanner.nextLine());

        if (dao.addStudent(new Student(0, name, email, department, year)))
            System.out.println("Student added successfully.");
    }

    private static void viewStudents() throws SQLException {
        List<Student> students = dao.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\nID | Name | Email | Department | Year");
        System.out.println("-------------------------------------------------------------");
        for (Student s : students) System.out.println(s);
    }

    private static void searchStudent() throws SQLException {
        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        Student student = dao.getStudentById(id);
        if (student == null) System.out.println("Student not found.");
        else System.out.println(student);
    }

    private static void updateStudent() throws SQLException {
        System.out.print("Enter student ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (dao.getStudentById(id) == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new email: ");
        String email = scanner.nextLine();
        System.out.print("Enter new department: ");
        String department = scanner.nextLine();
        System.out.print("Enter new year: ");
        int year = Integer.parseInt(scanner.nextLine());

        if (dao.updateStudent(new Student(id, name, email, department, year)))
            System.out.println("Student updated successfully.");
    }

    private static void deleteStudent() throws SQLException {
        System.out.print("Enter student ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (dao.deleteStudent(id))
            System.out.println("Student deleted successfully.");
        else
            System.out.println("Student not found.");
    }
}
