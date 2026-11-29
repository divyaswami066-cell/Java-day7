package StudentAcademicManagement;

import StudentAcademicManagement.dao.StudentDAO;
import StudentAcademicManagement.model.Student;
import StudentAcademicManagement.model.StudentMarks;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        StudentAcademicManager manager =
                new StudentAcademicManager(new StudentDAO());
        try {
            manager.loadData();
        } catch (SQLException e) {
            System.out.println("Could not load academic records: "
                    + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            manager.loadData();
                            System.out.println("Academic records refreshed.");
                            break;
                        case 2:
                            displayStudents(manager.getStudents());
                            break;
                        case 3:
                            searchStudent(scanner, manager);
                            break;
                        case 4:
                            displayDepartments(manager);
                            break;
                        case 5:
                            displayUniqueMarks(manager.getUniqueMarks());
                            break;
                        case 6:
                            displayAverage(manager.getAverageMarks());
                            break;
                        case 7:
                            displayAbove80(manager);
                            break;
                        case 8:
                            displayAcademicReport(scanner, manager);
                            break;
                        case 9:
                            manager.addStudent(readStudent(scanner));
                            System.out.println("Student added.");
                            break;
                        case 10:
                            manager.addMark(readMarks(scanner));
                            System.out.println("Student marks added.");
                            break;
                        case 11:
                            updateMarks(scanner, manager);
                            break;
                        case 12:
                            deleteStudent(scanner, manager);
                            break;
                        case 13:
                            deleteMark(scanner, manager);
                            break;
                        case 0:
                            running = false;
                            break;
                        default:
                            System.out.println("Choose a listed option.");
                    }
                } catch (SQLException | IllegalArgumentException e) {
                    System.out.println("Operation failed: " + e.getMessage());
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nStudent Academic Management");
        System.out.println("1. Retrieve/refresh students and marks");
        System.out.println("2. Display all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Display unique departments");
        System.out.println("5. Display unique marks in ascending order");
        System.out.println("6. Calculate average marks");
        System.out.println("7. Display students with marks above 80");
        System.out.println("8. Generate a student academic report");
        System.out.println("9. Add a student");
        System.out.println("10. Add student marks");
        System.out.println("11. Update marks");
        System.out.println("12. Delete a student and related marks");
        System.out.println("13. Delete a marks record");
        System.out.println("0. Exit");
    }

    private static void displayStudents(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student student : students) {
            student.displayDetails();
        }
    }

    private static void searchStudent(Scanner scanner,
            StudentAcademicManager manager) {
        int studentId = readInt(scanner, "Student ID: ");
        Optional<Student> student = manager.searchStudent(studentId);
        if (student.isPresent()) {
            System.out.println("Name from HashMap: "
                    + manager.getStudentNames().get(studentId));
            student.get().displayDetails();
        } else {
            System.out.println("Student not found in the HashMap.");
        }
    }

    private static void displayDepartments(StudentAcademicManager manager) {
        if (manager.getDepartments().isEmpty()) {
            System.out.println("No departments found.");
            return;
        }
        for (String department : manager.getDepartments()) {
            System.out.println(department);
        }
    }

    private static void displayUniqueMarks(TreeSet<Integer> marks) {
        if (marks.isEmpty()) {
            System.out.println("No marks found.");
            return;
        }
        System.out.println("Unique marks in ascending order: " + marks);
    }

    private static void displayAverage(OptionalDouble average) {
        if (average.isPresent()) {
            System.out.printf("Average marks: %.2f%n", average.getAsDouble());
        } else {
            System.out.println("No marks available to calculate an average.");
        }
    }

    private static void displayAbove80(StudentAcademicManager manager) {
        ArrayList<StudentMarks> records = manager.getMarksAbove(80);
        if (records.isEmpty()) {
            System.out.println("No students scored above 80.");
            return;
        }
        for (StudentMarks record : records) {
            Optional<Student> student =
                    manager.searchStudent(record.getStudentId());
            if (student.isPresent()) {
                System.out.printf("%s | %s | marks: %d%n",
                        student.get().getStudentName(),
                        record.getSubject(),
                        record.getMarks());
            }
        }
    }

    private static void displayAcademicReport(Scanner scanner,
            StudentAcademicManager manager) {
        int studentId = readInt(scanner, "Student ID: ");
        Optional<Student> student = manager.searchStudent(studentId);
        if (!student.isPresent()) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("\nAcademic report");
        student.get().displayDetails();
        ArrayList<StudentMarks> marks = manager.getMarksForStudent(studentId);
        if (marks.isEmpty()) {
            System.out.println("No marks recorded.");
        } else {
            System.out.println("Subject | Marks");
            for (StudentMarks record : marks) {
                System.out.printf("%s | %d%n",
                        record.getSubject(), record.getMarks());
            }
        }
        displayAverage(manager.getAverageMarksForStudent(studentId));
    }

    private static Student readStudent(Scanner scanner) {
        int studentId = readInt(scanner, "Student ID: ");
        System.out.print("Student name: ");
        String name = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        int age = readInt(scanner, "Age: ");
        return new Student(studentId, name, department, age);
    }

    private static StudentMarks readMarks(Scanner scanner) {
        int markId = readInt(scanner, "Mark ID: ");
        int studentId = readInt(scanner, "Student ID: ");
        System.out.print("Subject: ");
        String subject = scanner.nextLine();
        int marks = readInt(scanner, "Marks (0-100): ");
        return new StudentMarks(markId, studentId, subject, marks);
    }

    private static void updateMarks(Scanner scanner,
            StudentAcademicManager manager) throws SQLException {
        int markId = readInt(scanner, "Mark ID: ");
        int marks = readInt(scanner, "Updated marks (0-100): ");
        System.out.println(manager.updateMarks(markId, marks)
                ? "Database and collection marks updated."
                : "Marks record not found.");
    }

    private static void deleteStudent(Scanner scanner,
            StudentAcademicManager manager) throws SQLException {
        int studentId = readInt(scanner, "Student ID: ");
        System.out.println(manager.deleteStudent(studentId)
                ? "Student and related marks deleted."
                : "Student not found.");
    }

    private static void deleteMark(Scanner scanner,
            StudentAcademicManager manager) throws SQLException {
        int markId = readInt(scanner, "Mark ID: ");
        System.out.println(manager.deleteMark(markId)
                ? "Marks record deleted."
                : "Marks record not found.");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            }
        }
    }
}
