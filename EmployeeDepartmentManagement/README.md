# Employee Department Management

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `employee_department.sql` to create the database and tables.

The connection uses `jdbc:mysql://localhost:3306/employee_department_db`, user
`root`, and an empty password by default. Override these with
`EMPLOYEE_DEPARTMENT_DB_URL`, `EMPLOYEE_DEPARTMENT_DB_USER`, and
`EMPLOYEE_DEPARTMENT_DB_PASSWORD`.

Run `EmployeeDepartmentManagement.Main` to add departments and employees, search
by employee ID, view employees grouped by department, display employee/department
names using a JOIN, and calculate bonuses polymorphically. Bonus rates are 10%
for developers, 8% for testers, and 15% for managers. Add a department before
registering employees in it.
