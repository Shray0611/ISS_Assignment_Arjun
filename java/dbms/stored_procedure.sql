USE iss_db;

USE iss_db;

DELIMITER //
CREATE PROCEDURE GetStudentByCity(IN target_city VARCHAR(50))
BEGIN
    SELECT student_id, name, marks
    FROM students
    WHERE city = target_city;
END //
DELIMITER ;

-- calling the stored procedure 
CALL GetStudentByCity('Mumbai');