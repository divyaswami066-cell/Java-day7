package LibraryManagementSystem;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryDAO library = new LibraryDAO();
        try {
            library.loadBooks();
        } catch (SQLException e) {
            System.out.println("Could not load books: " + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            library.loadBooks();
                            System.out.println("Book records refreshed.");
                            break;
                        case 2:
                            library.displayBooks();
                            break;
                        case 3:
                            library.displayAuthors();
                            break;
                        case 4:
                            library.searchBook(readInt(scanner, "Book ID: "));
                            break;
                        case 5:
                            System.out.print("Category: ");
                            library.displayBooksByCategory(
                                    scanner.nextLine().trim());
                            break;
                        case 6:
                            updateAvailableCopies(scanner, library);
                            break;
                        case 7:
                            deleteBook(scanner, library);
                            break;
                        case 8:
                            library.addBook(readBook(scanner));
                            break;
                        case 9:
                            library.registerMember(readMember(scanner));
                            break;
                        case 10:
                            library.issueBook(
                                    readInt(scanner, "Book ID: "));
                            break;
                        case 11:
                            library.returnBook(
                                    readInt(scanner, "Book ID: "));
                            break;
                        case 12:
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
        System.out.println("\nLibrary Book Management");
        System.out.println("1. Retrieve/refresh books from database");
        System.out.println("2. Display all books");
        System.out.println("3. Display unique authors");
        System.out.println("4. Search book by ID");
        System.out.println("5. Display books by category");
        System.out.println("6. Update available copies");
        System.out.println("7. Delete a book");
        System.out.println("8. Add a book");
        System.out.println("9. Register member");
        System.out.println("10. Issue a book");
        System.out.println("11. Return a book");
        System.out.println("12. Display available books");
        System.out.println("0. Exit");
    }

    private static Book readBook(Scanner scanner) {
        int id = readInt(scanner, "Book ID: ");
        System.out.print("Book name: ");
        String name = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        int copies = readInt(scanner, "Available copies: ");
        return new Book(id, name, author, category, copies);
    }

    private static void updateAvailableCopies(Scanner scanner,
            LibraryDAO library) throws SQLException {
        int bookId = readInt(scanner, "Book ID: ");
        int copies = readInt(scanner, "New available copies: ");
        System.out.println(library.updateAvailableCopies(bookId, copies)
                ? "Database and ArrayList updated."
                : "Book not found.");
    }

    private static void deleteBook(Scanner scanner, LibraryDAO library)
            throws SQLException {
        int bookId = readInt(scanner, "Book ID: ");
        System.out.println(library.deleteBook(bookId)
                ? "Book deleted from database and ArrayList."
                : "Book not found.");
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
