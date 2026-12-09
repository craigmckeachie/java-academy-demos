-- Joins on Northwind (Workbook 7a, Section 4-1, pp. 77-81)
USE northwind;

-- 1. Each product, with its category name (two tables)
-- 77 rows: every product has a category
SELECT ProductID, ProductName, CategoryName
FROM products
JOIN categories
    ON products.CategoryID = categories.CategoryID;

-- 2. Each product, with its category name and its supplier's name (three tables)
-- 77 rows. CompanyName is in suppliers, customers and shippers, so say which table.
SELECT ProductName, CategoryName, suppliers.CompanyName
FROM products
JOIN categories
    ON products.CategoryID = categories.CategoryID
JOIN suppliers
    ON products.SupplierID = suppliers.SupplierID
ORDER BY ProductName;

-- 3. Which customers have never placed an order?
-- the LEFT JOIN keeps every customer; WHERE keeps the ones with no match
SELECT customers.CustomerID, customers.CompanyName
FROM customers
LEFT JOIN orders
    ON customers.CustomerID = orders.CustomerID
WHERE orders.OrderID IS NULL;
