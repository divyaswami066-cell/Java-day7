CREATE DATABASE IF NOT EXISTS student_names_db;
USE student_names_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL
);
