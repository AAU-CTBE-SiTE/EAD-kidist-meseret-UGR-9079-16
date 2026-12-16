CREATE DATABASE IF NOT EXISTS orderdb;
USE orderdb;

-- These table definitions match the JPA entities in Customer Service and Order Service.
CREATE TABLE IF NOT EXISTS customer (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    email VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS orders (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(255),
    customer_id BIGINT
);

-- Sample rows are inserted only when their IDs do not already exist.
INSERT IGNORE INTO customer (id, name, email) VALUES
(101, 'Abel Bekele', 'abel@example.com'),
(102, 'Hana Tadesse', 'hana@example.com'),
(103, 'Mekdes Alemu', 'mekdes@example.com');

INSERT IGNORE INTO orders (id, product_name, customer_id) VALUES
(1001, 'Samsung 29', 101),
(1002, 'Wireless Mouse', 101),
(1003, 'HP Laptop', 102),
(1004, 'USB-C Hub', 102),
(1005, 'Keyboard', 103);
