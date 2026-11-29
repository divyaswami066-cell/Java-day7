package StudentNameLinkedHashSet;

import java.sql.SQLException;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentNameManager manager =
                new StudentNameManager(new StudentNameDAO());
        try {
            manager.loadStudentNames();
        } catch (SQLException e) {
            System.out.println("Could not load student names: " + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            manager.loadStudentNames();
                            System.out.println("Student names refreshed.");
                            break;
                        case 2:
                            displayNames(manager.getStudentNames());
                            break;
                        case 3:
                            searchName(scanner, manager);
                            break;
                        case 4:
                            insertStudent(scanner, manager);
                            break;
                        case 5:
                            removeName(scanner, manager);
                            break;
                        case 6:
                            System.out.println("Unique student names: "
                                    + manager.getUniqueNameCount());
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
        System.out.println("\nStudent Name Management Using LinkedHashSet");
        System.out.println("1. Retrieve/refresh names from database");
        System.out.println("2. Display unique names in insertion order");
        System.out.println("3. Search for a name");
        System.out.println("4. Insert student in database and add name");
        System.out.println("5. Remove name from LinkedHashSet");
        System.out.println("6. Display number of unique names");
        System.out.println("0. Exit");
    }

    private static void displayNames(LinkedHashSet<String> names) {
        if (names.isEmpty()) {
            System.out.println("No student names found.");
            return;
        }
        for (String name : names) {
            System.out.println(name);
        }
    }

    private static void searchName(Scanner scanner,
                                   StudentNameManager manager) {
        System.out.print("Student name to search: ");
        String name = scanner.nextLine();
        System.out.println(manager.containsStudentName(name)
                ? "Student name exists in the LinkedHashSet."
                : "Student name does not exist in the LinkedHashSet.");
    }

    private static void insertStudent(Scanner scanner,
                                      StudentNameManager manager)
            throws SQLException {
        int studentId = readInt(scanner, "Student ID: ");
        System.out.print("Student name: ");
        String studentName = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        System.out.println(manager.insertStudent(studentId, studentName, department)
                ? "Student inserted; name added to the LinkedHashSet."
                : "Student inserted; duplicate name was already in the set.");
    }

    private static void removeName(Scanner scanner,
                                  StudentNameManager manager) {
        System.out.print("Student name to remove: ");
        String name = scanner.nextLine();
        System.out.println(manager.removeStudentName(name)
                ? "Name removed from the LinkedHashSet."
                : "Name was not in the LinkedHashSet.");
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
