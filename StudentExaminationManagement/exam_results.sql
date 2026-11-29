CREATE DATABASE IF NOT EXISTS exam_db;
USE exam_db;

CREATE TABLE IF NOT EXISTS exam_results (
    resultId INT PRIMARY KEY,
    studentId INT NOT NULL,
    studentName VARCHAR(100) NOT NULL,
    subject VARCHAR(50) NOT NULL,
    marks INT NOT NULL,
    result VARCHAR(20) NOT NULL
);
