# Student Management Using ArrayList

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `students.sql` to create the `student_arraylist_db` database and `students`
table with the requested snake_case columns.

The connection uses `jdbc:mysql://localhost:3306/student_arraylist_db`, user
`root`, and an empty password by default. Override these with
`STUDENT_ARRAYLIST_DB_URL`, `STUDENT_ARRAYLIST_DB_USER`, and
`STUDENT_ARRAYLIST_DB_PASSWORD` environment variables.

Run `StudentManagementArrayList.Main` to load records into an `ArrayList`,
display/search/filter them, insert students, update marks, delete records, and
view the list size. The in-memory list changes only after the corresponding
database operation succeeds.
