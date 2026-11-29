# Unique Product Category Management Using HashSet

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `products.sql` to create the `product_category_db` database and `products`
table.

The connection uses `jdbc:mysql://localhost:3306/product_category_db`, user
`root`, and an empty password by default. Override these with
`PRODUCT_CATEGORY_DB_URL`, `PRODUCT_CATEGORY_DB_USER`, and
`PRODUCT_CATEGORY_DB_PASSWORD` environment variables.

Run `UniqueProductCategoryManagement.Main` to retrieve product rows and collect
their trimmed category names in a `HashSet<String>`. Adding or removing a
category directly changes only the in-memory set; categories loaded from the
database return after refresh. Inserting a product writes it to MySQL and adds
its category to the set after the insert succeeds.
