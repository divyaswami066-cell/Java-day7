package StudentManagementArrayList;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager studentManager = new StudentManager(new StudentDAO());
        try {
            studentManager.loadStudents();
        } catch (SQLException e) {
            System.out.println("Could not load students: " + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            studentManager.loadStudents();
                            System.out.println("Student list refreshed.");
                            break;
                        case 2:
                            displayStudents(studentManager.getStudents());
                            break;
                        case 3:
                            searchStudent(scanner, studentManager);
                            break;
                        case 4:
                            displayByDepartment(scanner, studentManager);
                            break;
                        case 5:
                            studentManager.addStudent(readStudent(scanner));
                            System.out.println("Student inserted and added to the list.");
                            break;
                        case 6:
                            updateMarks(scanner, studentManager);
                            break;
                        case 7:
                            deleteStudent(scanner, studentManager);
                            break;
                        case 8:
                            System.out.println("Total students: "
                                    + studentManager.getStudentCount());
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
        System.out.println("\nStudent Management Using ArrayList");
        System.out.println("1. Retrieve/refresh students from database");
        System.out.println("2. Display all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Display students by department");
        System.out.println("5. Insert student");
        System.out.println("6. Update student marks");
        System.out.println("7. Delete student");
        System.out.println("8. Display total student count");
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
                                     StudentManager studentManager) {
        int studentId = readInt(scanner, "Student ID: ");
        Optional<Student> student = studentManager.searchStudent(studentId);
        if (student.isPresent()) {
            student.get().displayDetails();
        } else {
            System.out.println("Student not found in the ArrayList.");
        }
    }

    private static void displayByDepartment(Scanner scanner,
                                            StudentManager studentManager) {
        System.out.print("Department: ");
        String department = scanner.nextLine();
        displayStudents(studentManager.getStudentsByDepartment(department));
    }

    private static Student readStudent(Scanner scanner) {
        int id = readInt(scanner, "Student ID: ");
        System.out.print("Student name: ");
        String name = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        int age = readInt(scanner, "Age: ");
        double marks = readDouble(scanner, "Marks: ");
        return new Student(id, name, department, age, marks);
    }

    private static void updateMarks(Scanner scanner,
                                    StudentManager studentManager)
            throws SQLException {
        int studentId = readInt(scanner, "Student ID: ");
        double marks = readDouble(scanner, "New marks: ");
        System.out.println(studentManager.updateMarks(studentId, marks)
                ? "Database and ArrayList marks updated."
                : "Student not found in the ArrayList or database.");
    }

    private static void deleteStudent(Scanner scanner,
                                      StudentManager studentManager)
            throws SQLException {
        int studentId = readInt(scanner, "Student ID: ");
        System.out.println(studentManager.deleteStudent(studentId)
                ? "Database record deleted and student removed from the ArrayList."
                : "Student not found in the ArrayList or database.");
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

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
}
