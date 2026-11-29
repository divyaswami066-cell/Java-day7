# Online Order Management

This JDBC example requires MySQL and MySQL Connector/J on the classpath. Run
`shopping.sql` to create the `shopping_db` database and its `orders` table.

Connection settings can be overridden with `SHOPPING_DB_URL`,
`SHOPPING_DB_USER`, and `SHOPPING_DB_PASSWORD`. Defaults are
`jdbc:mysql://localhost:3306/shopping_db`, user `root`, and password
`MySQL123`.

Run `OnlineShoppingOrderManagement.Main` for the order menu. Orders are loaded
in `order_id` order into a `LinkedHashMap`, and pending orders are maintained
in a `LinkedList`. Processing the first pending order updates MySQL and
removes it from the queue. If you have the earlier schema, migrate or recreate
its `orders` table to use the columns in `shopping.sql`.
