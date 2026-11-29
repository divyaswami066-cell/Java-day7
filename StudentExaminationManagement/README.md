# Student Examination Management

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `exam_results.sql` to create the `exam_db` database and `exam_results` table.

The connection uses `jdbc:mysql://localhost:3306/exam_db`, user `root`, and an
empty password by default. Override these with `EXAM_DB_URL`, `EXAM_DB_USER`,
and `EXAM_DB_PASSWORD` environment variables.

Run `StudentExaminationManagement.Main` to insert results, retrieve a student's
marks, update or delete a result, list scores above 80, and calculate average
and highest marks with SQL aggregate functions. A score of 40 or higher is
stored as `Pass`; lower scores are stored as `Fail`.
