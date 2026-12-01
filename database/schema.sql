CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    department VARCHAR(100) NOT NULL,
    year INT NOT NULL
);

INSERT INTO students (name, email, department, year)
VALUES
('Ashwin K', 'ashwin@example.com', 'CSE', 2),
('Bhuvanesh S', 'bhuvanesh@example.com', 'CSE', 2)
ON DUPLICATE KEY UPDATE name = VALUES(name);
