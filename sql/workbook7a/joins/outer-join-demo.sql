-- LEFT JOIN (Workbook 7a, Section 4-1, pp. 78-81)
-- First run shop-setup.sql once.
USE shop;

-- 1. Every order, with its customer if there is one (LEFT JOIN)
SELECT order_id, item, orders.customer_id, name
FROM orders
-- TODO: LEFT JOIN and ON
