package StudentExaminationManagement;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ResultOperations operations = new ResultDAO();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            operations.insertResult(readStudentResult(scanner));
                            break;
                        case 2:
                            operations.retrieveMarksByStudentId(
                                    readInt(scanner, "Student ID: "));
                            break;
                        case 3:
                            int resultId = readInt(scanner, "Result ID: ");
                            int marks = readInt(scanner, "Updated marks: ");
                            operations.updateMarks(resultId, marks);
                            break;
                        case 4:
                            operations.deleteResult(
                                    readInt(scanner, "Result ID: "));
                            break;
                        case 5:
                            operations.displayStudentsAbove80();
                            break;
                        case 6:
                            operations.displayAverageMarks();
                            break;
                        case 7:
                            operations.displayHighestMarks();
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
        System.out.println("\nStudent Examination Management");
        System.out.println("1. Insert examination marks");
        System.out.println("2. Retrieve marks by student ID");
        System.out.println("3. Update marks by result ID");
        System.out.println("4. Delete result");
        System.out.println("5. Display students scoring above 80");
        System.out.println("6. Calculate average marks");
        System.out.println("7. Display highest marks");
        System.out.println("0. Exit");
    }

    private static StudentResult readStudentResult(Scanner scanner) {
        int resultId = readInt(scanner, "Result ID: ");
        int studentId = readInt(scanner, "Student ID: ");
        System.out.print("Student name: ");
        String studentName = scanner.nextLine();
        System.out.print("Subject: ");
        String subject = scanner.nextLine();
        int marks = readInt(scanner, "Marks (0-100): ");
        return new StudentResult(resultId, studentId, studentName, subject, marks);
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
