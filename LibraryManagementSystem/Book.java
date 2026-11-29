package LibraryManagementSystem;

public class Book {
    private final int bookId;
    private final String bookName;
    private final String author;
    private final String category;
    private final int availableCopies;

    public Book(int bookId, String bookName, String author, String category,
            int availableCopies) {
        if (bookId <= 0) {
            throw new IllegalArgumentException("Book ID must be positive.");
        }
        this.bookId = bookId;
        this.bookName = requireText(bookName, "Book name");
        this.author = requireText(author, "Author");
        this.category = requireText(category, "Category", 50);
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

    public String getCategory() {
        return category;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public Book withAvailableCopies(int copies) {
        return new Book(bookId, bookName, author, category, copies);
    }

    private String requireText(String value, String fieldName) {
        return requireText(value, fieldName, 100);
    }

    private String requireText(String value, String fieldName, int maxLength) {
        if (value == null || value.trim().isEmpty()
                || value.trim().length() > maxLength) {
            throw new IllegalArgumentException(fieldName
                    + " must contain 1 to " + maxLength + " characters.");
        }
        return value.trim();
    }
}
