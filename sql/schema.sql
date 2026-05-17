CREATE DATABASE IF NOT EXISTS student_management_db;
USE student_management_db;

CREATE TABLE IF NOT EXISTS students (
    student_id    INT PRIMARY KEY AUTO_INCREMENT,
    name          VARCHAR(100)  NOT NULL,
    email         VARCHAR(150)  UNIQUE NOT NULL,
    department    VARCHAR(50)   NOT NULL,
    year_of_study INT           NOT NULL,
    marks         DECIMAL(5,2)  NOT NULL,
    contact       VARCHAR(15)   NOT NULL,
    created_at    TIMESTAMP     DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CHECK (year_of_study BETWEEN 1 AND 4),
    CHECK (marks BETWEEN 0 AND 100)
);

CREATE INDEX idx_department ON students(department);
