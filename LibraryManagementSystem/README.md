# Library Management System

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `library.sql` to create the `library_db` database and its `books` and
`members` tables.

The connection uses `jdbc:mysql://localhost:3306/library_db`, user `root`, and an
empty password by default. Override these with `LIBRARY_DB_URL`,
`LIBRARY_DB_USER`, and `LIBRARY_DB_PASSWORD` environment variables.

Run `LibraryManagementSystem.Main` for the menu. Student members have a borrow
limit of 3 books and faculty members have a limit of 10. Issuing and returning
books updates `availableCopies`; the schema tracks stock counts but does not
record individual loans.
