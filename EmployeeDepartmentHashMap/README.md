# Employee Department Management Using HashMap

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `employees.sql` to create the `employee_hashmap_db` database and `employees`
table with the requested columns.

The connection uses `jdbc:mysql://localhost:3306/employee_hashmap_db`, user
`root`, and an empty password by default. Override these with
`EMPLOYEE_HASHMAP_DB_URL`, `EMPLOYEE_HASHMAP_DB_USER`, and
`EMPLOYEE_HASHMAP_DB_PASSWORD` environment variables.

Run `EmployeeDepartmentHashMap.Main` to load employees into a
`HashMap<Integer, Employee>`, display entries, search by key, filter by department,
insert employees, update salaries in both MySQL and the map, or remove an entry
from the map. Removing from the map does not delete the database row; refreshing
the map retrieves all rows again.
