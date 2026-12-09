-- LEFT JOIN (Workbook 7a, Section 4-1, pp. 78-81)
-- First run shop-setup.sql once.
USE shop;

-- 1. Every order, with its customer if there is one (LEFT JOIN)
-- 3 rows: order 203 appears, with NULL for name (customer 4 doesn't exist)
SELECT order_id, item, orders.customer_id, name
FROM orders
LEFT JOIN customers
    ON orders.customer_id = customers.customer_id;
