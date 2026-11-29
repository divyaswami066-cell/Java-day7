# Student Academic Management

This JDBC example requires MySQL and MySQL Connector/J on the classpath. Run
`students.sql` to create the `student_academic_db` database and its `students`
and `marks` tables.

Connection settings can be overridden with `STUDENT_ACADEMIC_DB_URL`,
`STUDENT_ACADEMIC_DB_USER`, and `STUDENT_ACADEMIC_DB_PASSWORD`. Defaults are
`jdbc:mysql://localhost:3306/student_academic_db`, user `root`, and password
`MySQL123`.

Run `StudentAcademicManagement.Main` for the interactive menu. The manager
loads students into an `ArrayList<Student>`, indexes departments in a
`HashSet<String>`, maps IDs to names in a `HashMap<Integer, String>`, and
maintains unique sorted scores in a `TreeSet<Integer>`. Marks are associated
with students through `student_id`; deleting a student also deletes their
marks via the foreign key.
