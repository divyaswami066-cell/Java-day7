CREATE DATABASE IF NOT EXISTS shopping_db;
USE shopping_db;

CREATE TABLE IF NOT EXISTS customers (
    customerId INT PRIMARY KEY,
    customerName VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS products (
    productId INT PRIMARY KEY,
    productName VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL
);

CREATE TABLE IF NOT EXISTS `orders` (
    orderId INT PRIMARY KEY,
    customerId INT NOT NULL,
    productId INT NOT NULL,
    quantity INT NOT NULL,
    totalAmount DOUBLE NOT NULL,
    CONSTRAINT fk_orders_customer FOREIGN KEY (customerId)
        REFERENCES customers(customerId),
    CONSTRAINT fk_orders_product FOREIGN KEY (productId)
        REFERENCES products(productId)
);
