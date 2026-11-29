# Employee Salary Ranking Using TreeMap

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `employees.sql` to create the `employee_salary_tree_db` database and
`employees` table.

The connection uses `jdbc:mysql://localhost:3306/employee_salary_tree_db`, user
`root`, and an empty password by default. Override these with
`EMPLOYEE_SALARY_TREE_DB_URL`, `EMPLOYEE_SALARY_TREE_DB_USER`, and
`EMPLOYEE_SALARY_TREE_DB_PASSWORD` environment variables.

Run `EmployeeSalaryTreeMap.Main` to retrieve salaries into a
`TreeMap<Integer, Double>`, search and display records, compute highest, lowest,
and average salaries from the map values, filter salaries above 50,000, and
update salaries in both MySQL and the map.
