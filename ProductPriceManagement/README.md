# Product Price Management Using HashMap and ArrayList

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `products.sql` to create the `product_price_db` database and `products` table.

The connection uses `jdbc:mysql://localhost:3306/product_price_db`, user `root`,
and an empty password by default. Override these with `PRODUCT_PRICE_DB_URL`,
`PRODUCT_PRICE_DB_USER`, and `PRODUCT_PRICE_DB_PASSWORD` environment variables.

Run `ProductPriceManagement.Main` to load products into an `ArrayList<Product>`
and product ID-to-price pairs into a `HashMap<Integer, Double>`. Price changes
are written to MySQL first and then applied to both collections.
