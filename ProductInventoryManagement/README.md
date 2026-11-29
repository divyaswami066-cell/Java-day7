# Product Inventory Management

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `products.sql` to create the `product_db` database and `products` table.

The connection uses `jdbc:mysql://localhost:3306/product_db`, user `root`, and an
empty password by default. Override these with `PRODUCT_DB_URL`,
`PRODUCT_DB_USER`, and `PRODUCT_DB_PASSWORD` environment variables.

Run `ProductInventoryManagement.Main` and use the menu to add, view, search,
update, and delete products or display products whose stock is at or below a
chosen threshold. Product IDs are supplied by the user.
