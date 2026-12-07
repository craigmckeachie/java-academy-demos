-- INNER JOIN (Workbook 7a, Section 4-1, pp. 74-77)
-- First run join-demo-setup.sql once.
USE join_demo;

-- 1. The two tables on their own
SELECT * FROM customers;
SELECT * FROM orders;

-- 2. Each order, with the name of the customer who placed it
-- 2 rows: Alice twice. Bob and Carol have no orders; order 203's customer doesn't exist.
SELECT customers.customer_id, name, order_id, item
FROM customers
INNER JOIN orders
    ON customers.customer_id = orders.customer_id;

-- 3. JOIN without INNER: the same query (p. 76)
-- JOIN means INNER JOIN
SELECT customers.customer_id, name, order_id, item
FROM customers
JOIN orders
    ON customers.customer_id = orders.customer_id;

-- 4. Northwind: each product, with its category name
-- 77 rows
SELECT ProductID, ProductName, CategoryName
FROM northwind.products
JOIN northwind.categories
    ON products.CategoryID = categories.CategoryID;
