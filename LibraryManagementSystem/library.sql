CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

CREATE TABLE IF NOT EXISTS books (
    bookId INT PRIMARY KEY,
    bookName VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    availableCopies INT NOT NULL
);

CREATE TABLE IF NOT EXISTS members (
    memberId INT PRIMARY KEY,
    memberName VARCHAR(100) NOT NULL,
    memberType VARCHAR(30) NOT NULL
);
