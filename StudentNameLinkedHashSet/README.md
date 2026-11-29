# Student Name Management Using LinkedHashSet

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `students.sql` to create the `student_names_db` database and `students` table.

The connection uses `jdbc:mysql://localhost:3306/student_names_db`, user `root`,
and an empty password by default. Override these with `STUDENT_NAMES_DB_URL`,
`STUDENT_NAMES_DB_USER`, and `STUDENT_NAMES_DB_PASSWORD` environment variables.

Run `StudentNameLinkedHashSet.Main` to retrieve names ordered by student ID and
store unique trimmed names in a `LinkedHashSet`. In-memory name removal is not a
database deletion; removed names return after refreshing if database records
still contain them. Adding a student inserts the full record before adding the
name to the set.
