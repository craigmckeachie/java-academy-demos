-- Three tables, and outer joins (Workbook 7a, Section 4-1, pp. 77-81)
USE northwind;

-- 1. Each product, with its category name and its supplier's name (three tables)
SELECT ProductName, CategoryName
FROM products
-- TODO: JOIN categories, then JOIN suppliers
ORDER BY ProductName;

-- 2. join_demo: every order, with its customer if there is one (LEFT JOIN)
SELECT order_id, item, orders.customer_id, name
FROM join_demo.orders
-- TODO: LEFT JOIN and ON

-- 3. Northwind: which customers have never placed an order?
SELECT customers.CustomerID, customers.CompanyName
FROM customers
-- TODO: LEFT JOIN and ON, then WHERE
