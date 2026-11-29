CREATE DATABASE IF NOT EXISTS student_arraylist_db;
USE student_arraylist_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    age INT NOT NULL,
    marks DOUBLE NOT NULL
);
