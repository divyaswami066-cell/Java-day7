# Library Book Management

This JDBC example requires MySQL and the MySQL Connector/J driver on the
classpath. Run `library.sql` to create the `library_db` database and its
`books` and `members` tables. The `books` table uses `book_id`, `book_name`,
`author`, `category`, and `available_copies`.

The connection uses `jdbc:mysql://localhost:3306/library_db` and user `root`
by default. Override the connection settings with `LIBRARY_DB_URL`,
`LIBRARY_DB_USER`, and `LIBRARY_DB_PASSWORD`.

Run `LibraryManagementSystem.Main` for the menu. The application loads books
into an `ArrayList<Book>` and unique authors into a `HashSet<String>`. It can
display and search books, filter by category, update copies, and delete books
in both MySQL and the in-memory list. Student members have a borrow limit of 3
books and faculty members have a limit of 10.

If you already created the earlier version of this schema, migrate or recreate
its `books` table to add `category` and use the column names above before
running this version.
