# Customer Contact Directory Using TreeMap

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `customers.sql` to create the `customer_directory_db` database and `customers`
table.

The connection uses `jdbc:mysql://localhost:3306/customer_directory_db`, user
`root`, and an empty password by default. Override these with
`CUSTOMER_DIRECTORY_DB_URL`, `CUSTOMER_DIRECTORY_DB_USER`, and
`CUSTOMER_DIRECTORY_DB_PASSWORD` environment variables.

Run `CustomerContactDirectoryTreeMap.Main` to load and manage customers in a
`TreeMap<Integer, Customer>`. Customers are displayed in ascending ID order;
phone updates are written to MySQL before the matching TreeMap object is changed.
