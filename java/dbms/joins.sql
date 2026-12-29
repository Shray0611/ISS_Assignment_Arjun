USE iss_db;

-- Basic SELECT, DISTINCT, WHERE, AND/OR, ORDER BY
SELECT DISTINCT city FROM students;

SELECT student_id AS id, name AS student_name, marks
FROM students
WHERE marks >= 80 AND (city = 'Mumbai' OR city = 'Pune')
ORDER BY marks DESC;

-- Top N rows - MySQL uses LIMIT
SELECT * FROM students ORDER BY marks DESC LIMIT 2;

-- LIKE & Wildcards, IN, BETWEEN
SELECT * FROM students WHERE name LIKE 'A%';         -- starts with A
SELECT * FROM students WHERE city IN ('Mumbai', 'Pune');
SELECT * FROM students WHERE marks BETWEEN 75 AND 90;

-- UPDATE and DELETE
UPDATE students SET marks = 90.00 WHERE name = 'Arjun';
DELETE FROM students WHERE name = 'TempUser';

-- NULL values & Null functions
SELECT name, IFNULL(email, 'Not Provided') AS contact_email
FROM students
WHERE email IS NULL OR email IS NOT NULL;

-- GROUP BY, Aggregate Functions & HAVING
SELECT dept_id, COUNT(*) AS total_students, AVG(marks) AS avg_marks
FROM students
GROUP BY dept_id
HAVING AVG(marks) >= 80;


-- JOINS
-- INNER JOIN - only matching rows
SELECT s.name, d.dept_name
FROM students s
INNER JOIN departments d ON s.dept_id = d.dept_id;

-- LEFT JOIN - all students, even without a department
SELECT s.name, d.dept_name
FROM students s
LEFT JOIN departments d ON s.dept_id = d.dept_id;

-- RIGHT JOIN - all departments, even with no students
SELECT s.name, d.dept_name
FROM students s
RIGHT JOIN departments d ON s.dept_id = d.dept_id;

-- FULL OUTER JOIN 
SELECT s.name, d.dept_name FROM students s LEFT JOIN departments d ON s.dept_id = d.dept_id
UNION
SELECT s.name, d.dept_name FROM students s RIGHT JOIN departments d ON s.dept_id = d.dept_id;
