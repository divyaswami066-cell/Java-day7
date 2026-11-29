CREATE DATABASE IF NOT EXISTS hospital_db;
USE hospital_db;

CREATE TABLE IF NOT EXISTS patients (
    patientId INT PRIMARY KEY,
    patientName VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    disease VARCHAR(100) NOT NULL,
    doctorName VARCHAR(100) NOT NULL,
    consultationFee DOUBLE NOT NULL
);
