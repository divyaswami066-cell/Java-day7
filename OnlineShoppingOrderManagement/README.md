# Online Shopping Order Management

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `shopping.sql` to create the `shopping_db` database and its customer, product,
and order tables.

The connection uses `jdbc:mysql://localhost:3306/shopping_db`, user `root`, and
an empty password by default. Override these with `SHOPPING_DB_URL`,
`SHOPPING_DB_USER`, and `SHOPPING_DB_PASSWORD` environment variables.

Run `OnlineShoppingOrderManagement.Main` to insert customers and products,
create orders, and display joined order details. Order totals are calculated
from the product price and quantity; customer and product rows must be inserted
before an order referencing them can be created.
