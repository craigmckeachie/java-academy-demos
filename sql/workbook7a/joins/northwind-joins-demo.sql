-- Joins on Northwind (Workbook 7a, Section 4-1, pp. 77-81)
USE northwind;

-- 1. Each product, with its category name (two tables)
SELECT ProductID, ProductName, CategoryName
FROM products
-- TODO: JOIN and ON

-- 2. Each product, with its category name and its supplier's name (three tables)
SELECT ProductName, CategoryName
FROM products
-- TODO: JOIN categories, then JOIN suppliers
ORDER BY ProductName;

-- 3. Which customers have never placed an order?
SELECT customers.CustomerID, customers.CompanyName
FROM customers
-- TODO: LEFT JOIN and ON, then WHERE
