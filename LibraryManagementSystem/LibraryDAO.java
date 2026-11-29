package LibraryManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LibraryDAO {
    public void addBook(Book book) throws SQLException {
        String sql = "INSERT INTO books "
                   + "(bookId, bookName, author, availableCopies) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, book.getBookId());
            statement.setString(2, book.getBookName());
            statement.setString(3, book.getAuthor());
            statement.setInt(4, book.getAvailableCopies());
            statement.executeUpdate();
            System.out.println("Book added successfully.");
        }
    }

    public void displayBooks() throws SQLException {
        String sql = "SELECT bookId, bookName, author, availableCopies "
                   + "FROM books ORDER BY bookId";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            displayBookResults(results, "No books found.");
        }
    }

    public void searchBook(int bookId) throws SQLException {
        String sql = "SELECT bookId, bookName, author, availableCopies "
                   + "FROM books WHERE bookId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    printBook(results);
                } else {
                    System.out.println("Book not found.");
                }
            }
        }
    }

    public void registerMember(LibraryMember member) throws SQLException {
        String sql = "INSERT INTO members (memberId, memberName, memberType) "
                   + "VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, member.getMemberId());
            statement.setString(2, member.getMemberName());
            statement.setString(3, member.getMemberType());
            statement.executeUpdate();
            System.out.println(member.getMemberType()
                    + " member registered. Borrow limit: "
                    + member.calculateBorrowLimit() + " books.");
        }
    }

    public void issueBook(int bookId) throws SQLException {
        String sql = "UPDATE books SET availableCopies = availableCopies - 1 "
                   + "WHERE bookId = ? AND availableCopies > 0";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookId);
            System.out.println(statement.executeUpdate() > 0
                    ? "Book issued. Available copies decreased by one."
                    : "Book not found or no copies are available.");
        }
    }

    public void returnBook(int bookId) throws SQLException {
        String sql = "UPDATE books SET availableCopies = availableCopies + 1 "
                   + "WHERE bookId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookId);
            System.out.println(statement.executeUpdate() > 0
                    ? "Book returned. Available copies increased by one."
                    : "Book not found.");
        }
    }

    public void displayAvailableBooks() throws SQLException {
        String sql = "SELECT bookId, bookName, author, availableCopies "
                   + "FROM books WHERE availableCopies > 0 ORDER BY bookId";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            displayBookResults(results, "No books are currently available.");
        }
    }

    private void displayBookResults(ResultSet results, String emptyMessage)
            throws SQLException {
        boolean found = false;
        while (results.next()) {
            found = true;
            printBook(results);
        }
        if (!found) {
            System.out.println(emptyMessage);
        }
    }

    private void printBook(ResultSet results) throws SQLException {
        System.out.printf("%d | %s | %s | available: %d%n",
                results.getInt("bookId"),
                results.getString("bookName"),
                results.getString("author"),
                results.getInt("availableCopies"));
    }
}
