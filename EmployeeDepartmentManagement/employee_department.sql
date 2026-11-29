CREATE DATABASE IF NOT EXISTS employee_department_db;
USE employee_department_db;

CREATE TABLE IF NOT EXISTS departments (
    departmentId INT PRIMARY KEY,
    departmentName VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS employees (
    employeeId INT PRIMARY KEY,
    employeeName VARCHAR(100) NOT NULL,
    jobTitle VARCHAR(30) NOT NULL,
    salary DOUBLE NOT NULL,
    departmentId INT NOT NULL,
    CONSTRAINT fk_employees_department FOREIGN KEY (departmentId)
        REFERENCES departments(departmentId)
);
