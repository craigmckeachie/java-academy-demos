-- INNER JOIN (Workbook 7a, Section 4-1, pp. 74-77)
-- First run shop-setup.sql once.
USE shop;

-- 1. The two tables on their own
SELECT * FROM customers;
SELECT * FROM orders;

-- 2. The pattern (p. 75): table1, table2, and the column they share
-- SELECT column1, column2, ...
-- FROM table1
-- INNER JOIN table2
--     ON table1.column-name = table2.column-name;

-- 3. Each order, with the name of the customer who placed it
-- table1 = orders, table2 = customers, the shared column = customer_id
-- 2 rows: both of Alice's orders. Order 203's customer doesn't exist; Bob and Carol have no orders.
SELECT order_id, item, orders.customer_id, name
FROM orders
INNER JOIN customers
    ON orders.customer_id = customers.customer_id;

-- 4. JOIN without INNER: the same query (p. 76)
-- JOIN means INNER JOIN
SELECT order_id, item, orders.customer_id, name
FROM orders
JOIN customers
    ON orders.customer_id = customers.customer_id;
