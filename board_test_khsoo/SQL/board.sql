-- Active: 1769407808565@@127.0.0.1@3306@durudurub
DROP table board;

CREATE TABLE board (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content TEXT,
    writer VARCHAR(50),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);