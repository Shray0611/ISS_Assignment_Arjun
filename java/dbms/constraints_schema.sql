
-- 1. Create Database
CREATE DATABASE iss_db;
USE iss_db;

-- 2. Create Tables with Constraints
CREATE TABLE departments (
    dept_id INT PRIMARY KEY AUTO_INCREMENT,
    dept_name VARCHAR(50) NOT NULL UNIQUE
);

-- 3. Insert Sample Data
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    age INT CHECK (age >= 16),
    marks DECIMAL(5,2) DEFAULT 0.00,
    dept_id INT,
    city VARCHAR(50),
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);

-- 4. Index, Alter, View, and Drop
INSERT INTO departments (dept_name) VALUES ('IT'), ('CS'), ('EXTC');

INSERT INTO students (name, email, age, marks, dept_id, city) VALUES
('Arjun',  'arjun@example.com',  20, 88.50, 1,    'Mumbai'),
('Meera',  'meera@example.com',  21, 92.00, 1,    'Pune'),
('Rohan',  'rohan@example.com',  19, 74.25, 2,    'Mumbai'),
('Zoya',   NULL,                 22, 81.00, NULL, 'Nashik'),
('Kabir',  'kabir@example.com',  20, 67.50, 3,    'Pune'),
('Ananya', 'ananya@example.com', 21, 95.00, 2,    'Mumbai'),
('Siddharth', 'sid@example.com', 23, 79.00, 1,    'Nagpur'),
('Priya',  'priya@example.com',  19, 84.75, 3,    'Thane'),
('Vikram', 'vikram@example.com', 22, 58.00, 2,    'Nashik'),
('Neha',   'neha@example.com',   20, 91.25, 1,    'Thane');

CREATE INDEX idx_student_name ON students(name);

ALTER TABLE students ADD COLUMN grade CHAR(1);
ALTER TABLE students DROP COLUMN grade;

CREATE VIEW high_scorers AS
SELECT student_id, name, marks
FROM students
WHERE marks >= 80;

SELECT * FROM high_scorers;