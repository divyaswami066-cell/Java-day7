package LibraryManagementSystem;

public class Book {
    private final int bookId;
    private final String bookName;
    private final String author;
    private final int availableCopies;

    public Book(int bookId, String bookName, String author, int availableCopies) {
        if (bookId <= 0) {
            throw new IllegalArgumentException("Book ID must be positive.");
        }
        this.bookId = bookId;
        this.bookName = requireText(bookName, "Book name");
        this.author = requireText(author, "Author");
        if (availableCopies < 0) {
            throw new IllegalArgumentException(
                    "Available copies cannot be negative.");
        }
        this.availableCopies = availableCopies;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    private String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty() || value.length() > 100) {
            throw new IllegalArgumentException(fieldName
                    + " must contain 1 to 100 characters.");
        }
        return value.trim();
    }
}
