-- Three tables, and outer joins (Workbook 7a, Section 4-1, pp. 77-81)
USE northwind;

-- 1. Each product, with its category name and its supplier's name (three tables)
-- 77 rows. CompanyName is in suppliers, customers and shippers, so say which table.
SELECT ProductName, CategoryName, suppliers.CompanyName
FROM products
JOIN categories
    ON products.CategoryID = categories.CategoryID
JOIN suppliers
    ON products.SupplierID = suppliers.SupplierID
ORDER BY ProductName;

-- 2. join_demo: every order, with its customer if there is one (LEFT JOIN)
-- 3 rows: order 203 appears, with NULL for name (customer 4 doesn't exist)
SELECT order_id, item, orders.customer_id, name
FROM join_demo.orders
LEFT JOIN join_demo.customers
    ON orders.customer_id = customers.customer_id;

-- 3. Northwind: which customers have never placed an order?
-- the LEFT JOIN keeps every customer; WHERE keeps the ones with no match
SELECT customers.CustomerID, customers.CompanyName
FROM customers
LEFT JOIN orders
    ON customers.CustomerID = orders.CustomerID
WHERE orders.OrderID IS NULL;
