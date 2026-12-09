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
SELECT order_id, item, orders.customer_id, name
-- TODO: FROM, INNER JOIN and ON

-- 4. JOIN without INNER: the same query (p. 76)
SELECT order_id, item, orders.customer_id, name
-- TODO: query 3's FROM, JOIN and ON, without INNER
