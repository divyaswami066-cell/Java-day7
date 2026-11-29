CREATE DATABASE IF NOT EXISTS vehicle_rental_db;
USE vehicle_rental_db;

CREATE TABLE IF NOT EXISTS vehicles (
    vehicleId INT PRIMARY KEY,
    vehicleName VARCHAR(100) NOT NULL,
    vehicleType VARCHAR(50) NOT NULL,
    rentPerDay DOUBLE NOT NULL,
    availability VARCHAR(20) NOT NULL
);
