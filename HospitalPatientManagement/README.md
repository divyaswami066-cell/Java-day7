# Hospital Patient Management

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `hospital.sql` to create the `hospital_db` database and `patients` table.

The connection uses `jdbc:mysql://localhost:3306/hospital_db`, user `root`, and
an empty password by default. Override these with `HOSPITAL_DB_URL`,
`HOSPITAL_DB_USER`, and `HOSPITAL_DB_PASSWORD` environment variables.

Run `HospitalPatientManagement.Main` for the menu. `Person` is the abstract
parent class; `Patient` and `Doctor` override `displayDetails()`. The patient
table stores the assigned doctor's name and consultation fee with each record.
