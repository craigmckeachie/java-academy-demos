-- INNER JOIN (Workbook 7a, Section 4-1, pp. 74-77)
-- First run join-demo-setup.sql once.
USE join_demo;

-- 1. The two tables on their own
SELECT * FROM customers;
SELECT * FROM orders;

-- 2. Each order, with the name of the customer who placed it
SELECT customers.customer_id, name, order_id, item
-- TODO: FROM, INNER JOIN and ON

-- 3. JOIN without INNER: the same query (p. 76)
SELECT customers.customer_id, name, order_id, item
-- TODO: query 2's FROM, JOIN and ON, without INNER

-- 4. Northwind: each product, with its category name
SELECT ProductID, ProductName, CategoryName
FROM northwind.products
-- TODO: JOIN and ON
