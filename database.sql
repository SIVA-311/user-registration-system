-- Drop database if exists (optional)
DROP DATABASE IF EXISTS user_db;

-- Create database
CREATE DATABASE user_db;
USE user_db;

-- Create users table
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

-- Insert sample data (optional)
INSERT INTO users (name, email, password) VALUES 
('Test User', 'test@example.com', 'password123');

-- Verify the table
DESCRIBE users;
SELECT * FROM users;