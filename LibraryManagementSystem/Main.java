package LibraryManagementSystem;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryDAO library = new LibraryDAO();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            library.addBook(readBook(scanner));
                            break;
                        case 2:
                            library.displayBooks();
                            break;
                        case 3:
                            library.searchBook(readInt(scanner, "Book ID: "));
                            break;
                        case 4:
                            library.registerMember(readMember(scanner));
                            break;
                        case 5:
                            library.issueBook(readInt(scanner, "Book ID: "));
                            break;
                        case 6:
                            library.returnBook(readInt(scanner, "Book ID: "));
                            break;
                        case 7:
                            library.displayAvailableBooks();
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
        System.out.println("\nLibrary Management");
        System.out.println("1. Add book");
        System.out.println("2. Display all books");
        System.out.println("3. Search book by ID");
        System.out.println("4. Register member");
        System.out.println("5. Issue book");
        System.out.println("6. Return book");
        System.out.println("7. Display available books");
        System.out.println("0. Exit");
    }

    private static Book readBook(Scanner scanner) {
        int id = readInt(scanner, "Book ID: ");
        System.out.print("Book name: ");
        String name = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        int copies = readInt(scanner, "Available copies: ");
        return new Book(id, name, author, copies);
    }

    private static LibraryMember readMember(Scanner scanner) {
        int id = readInt(scanner, "Member ID: ");
        System.out.print("Member name: ");
        String name = scanner.nextLine();
        System.out.print("Member type (student/faculty): ");
        String type = scanner.nextLine().trim();

        if ("student".equalsIgnoreCase(type)) {
            return new StudentMember(id, name);
        }
        if ("faculty".equalsIgnoreCase(type)) {
            return new FacultyMember(id, name);
        }
        throw new IllegalArgumentException(
                "Member type must be student or faculty.");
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
