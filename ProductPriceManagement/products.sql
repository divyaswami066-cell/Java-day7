CREATE DATABASE IF NOT EXISTS product_price_db;
USE product_price_db;

CREATE TABLE IF NOT EXISTS products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL,
    stock_quantity INT NOT NULL
);
