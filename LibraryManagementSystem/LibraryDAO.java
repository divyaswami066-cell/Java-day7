package LibraryManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;

public class LibraryDAO {
    private final ArrayList<Book> books = new ArrayList<>();
    private final HashSet<String> authors = new HashSet<>();
    private boolean booksLoaded;

    public ArrayList<Book> getBooks() {
        return new ArrayList<>(books);
    }

    public HashSet<String> getAuthors() {
        return new HashSet<>(authors);
    }

    public void loadBooks() throws SQLException {
        String sql = "SELECT book_id, book_name, author, category, "
                   + "available_copies FROM books ORDER BY book_id";
        ArrayList<Book> loadedBooks = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                loadedBooks.add(new Book(
                        results.getInt("book_id"),
                        results.getString("book_name"),
                        results.getString("author"),
                        results.getString("category"),
                        results.getInt("available_copies")));
            }
        }

        books.clear();
        books.addAll(loadedBooks);
        refreshAuthors();
        booksLoaded = true;
    }

    public void addBook(Book book) throws SQLException {
        String sql = "INSERT INTO books "
                   + "(book_id, book_name, author, category, available_copies) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, book.getBookId());
            statement.setString(2, book.getBookName());
            statement.setString(3, book.getAuthor());
            statement.setString(4, book.getCategory());
            statement.setInt(5, book.getAvailableCopies());
            statement.executeUpdate();
        }
        if (booksLoaded) {
            books.add(book);
            authors.add(book.getAuthor());
        } else {
            loadBooks();
        }
        System.out.println("Book added successfully.");
    }

    public void displayBooks() {
        displayBookList(books, "No books found.");
    }

    public void displayAuthors() {
        if (authors.isEmpty()) {
            System.out.println("No authors found.");
            return;
        }
        for (String author : authors) {
            System.out.println(author);
        }
    }

    public void searchBook(int bookId) {
        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("Book not found.");
        } else {
            printBook(book);
        }
    }

    public void displayBooksByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }
        ArrayList<Book> matchingBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getCategory().equalsIgnoreCase(category.trim())) {
                matchingBooks.add(book);
            }
        }
        displayBookList(matchingBooks, "No books found in that category.");
    }

    public boolean updateAvailableCopies(int bookId, int copies)
            throws SQLException {
        if (copies < 0) {
            throw new IllegalArgumentException(
                    "Available copies cannot be negative.");
        }
        String sql = "UPDATE books SET available_copies = ? WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, copies);
            statement.setInt(2, bookId);
            if (statement.executeUpdate() == 0
                    && !bookExists(connection, bookId)) {
                return false;
            }
        }
        if (!booksLoaded || !replaceCachedBook(bookId, copies)) {
            loadBooks();
        }
        return true;
    }

    public boolean deleteBook(int bookId) throws SQLException {
        String sql = "DELETE FROM books WHERE book_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookId);
            if (statement.executeUpdate() == 0) {
                return false;
            }
        }

        if (booksLoaded) {
            for (int i = 0; i < books.size(); i++) {
                if (books.get(i).getBookId() == bookId) {
                    books.remove(i);
                    break;
                }
            }
            refreshAuthors();
        } else {
            loadBooks();
        }
        return true;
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
        String sql = "UPDATE books SET available_copies = available_copies - 1 "
                   + "WHERE book_id = ? AND available_copies > 0";

        boolean updated;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookId);
            updated = statement.executeUpdate() > 0;
        }
        if (updated) {
            adjustCachedCopies(bookId, -1);
            System.out.println("Book issued. Available copies decreased by one.");
        } else {
            System.out.println("Book not found or no copies are available.");
        }
    }

    public void returnBook(int bookId) throws SQLException {
        String sql = "UPDATE books SET available_copies = available_copies + 1 "
                   + "WHERE book_id = ?";

        boolean updated;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookId);
            updated = statement.executeUpdate() > 0;
        }
        if (updated) {
            adjustCachedCopies(bookId, 1);
            System.out.println("Book returned. Available copies increased by one.");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void displayAvailableBooks() {
        ArrayList<Book> availableBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getAvailableCopies() > 0) {
                availableBooks.add(book);
            }
        }
        displayBookList(availableBooks, "No books are currently available.");
    }

    private Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }

    private boolean bookExists(Connection connection, int bookId)
            throws SQLException {
        String sql = "SELECT 1 FROM books WHERE book_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookId);
            try (ResultSet results = statement.executeQuery()) {
                return results.next();
            }
        }
    }

    private boolean replaceCachedBook(int bookId, int copies) {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getBookId() == bookId) {
                books.set(i, book.withAvailableCopies(copies));
                return true;
            }
        }
        return false;
    }

    private void adjustCachedCopies(int bookId, int difference)
            throws SQLException {
        Book book = findBookById(bookId);
        if (!booksLoaded || book == null) {
            loadBooks();
            return;
        }
        replaceCachedBook(bookId, book.getAvailableCopies() + difference);
    }

    private void refreshAuthors() {
        authors.clear();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
    }

    private void displayBookList(ArrayList<Book> bookList,
            String emptyMessage) {
        if (bookList.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (Book book : bookList) {
            printBook(book);
        }
    }

    private void printBook(Book book) {
        System.out.printf("%d | %s | %s | %s | available: %d%n",
                book.getBookId(),
                book.getBookName(),
                book.getAuthor(),
                book.getCategory(),
                book.getAvailableCopies());
    }
}
