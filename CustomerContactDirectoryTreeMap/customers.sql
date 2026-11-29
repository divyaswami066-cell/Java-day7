CREATE DATABASE IF NOT EXISTS customer_directory_db;
USE customer_directory_db;

CREATE TABLE IF NOT EXISTS customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(15) NOT NULL,
    city VARCHAR(50) NOT NULL
);
