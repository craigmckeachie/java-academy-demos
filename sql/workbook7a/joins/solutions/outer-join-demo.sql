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

-- 2. join_demo: every customer, with their orders if they have any (LEFT JOIN)
-- 4 rows: Bob and Carol appear, with NULL for the order columns
SELECT customers.customer_id, name, order_id, item
FROM join_demo.customers
LEFT JOIN join_demo.orders
    ON customers.customer_id = orders.customer_id;

-- 3. join_demo: every order, with its customer if there is one (RIGHT JOIN)
-- 3 rows: order 203 appears, with NULL for the customer columns
SELECT customers.customer_id, name, order_id, item
FROM join_demo.customers
RIGHT JOIN join_demo.orders
    ON customers.customer_id = orders.customer_id;

-- 4. Northwind: which customers have never placed an order?
-- the LEFT JOIN keeps every customer; WHERE keeps the ones with no match
SELECT customers.CustomerID, customers.CompanyName
FROM customers
LEFT JOIN orders
    ON customers.CustomerID = orders.CustomerID
WHERE orders.OrderID IS NULL;
