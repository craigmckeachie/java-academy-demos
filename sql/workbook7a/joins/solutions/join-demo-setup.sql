-- Two small tables for the join demos: customers, and their orders.
-- Run this whole file once (the blue Run button, Cmd+Enter / Ctrl+Enter).
-- Running it again starts the join_demo database over.
DROP DATABASE IF EXISTS join_demo;
CREATE DATABASE join_demo;
USE join_demo;

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    name VARCHAR(30) NOT NULL
);

CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    item VARCHAR(30) NOT NULL
);

INSERT INTO customers (customer_id, name)
VALUES (1, 'Alice'), (2, 'Bob'), (3, 'Carol');

-- Order 203 is for customer 4, who isn't in customers.
-- (A real database would stop that with a foreign key. Here it shows what an outer join does.)
INSERT INTO orders (order_id, customer_id, item)
VALUES (201, 1, 'Book'), (202, 1, 'Pen'), (203, 4, 'Keyboard');
