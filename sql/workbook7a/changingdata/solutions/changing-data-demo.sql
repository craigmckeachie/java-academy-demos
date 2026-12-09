-- INSERT, UPDATE and DELETE (Workbook 7a, Section 5-1, pp. 87-92)
-- These change Sakila's data. To undo everything, run sakila-schema.sql and sakila-data.sql again.
USE sakila;

-- 1. Add Zimbabwe to the country table (p. 88)
-- Sakila already has 109 countries; 110 is free
INSERT INTO country (country_id, country, last_update)
VALUES (110, 'Zimbabwe', NOW());

-- 2. Check it's there
SELECT * FROM country WHERE country_id = 110;

-- 3. Let MySQL pick the ID (auto_increment)
-- DESCRIBE shows country_id is the primary key (Key = PRI) and auto_increment (Extra)
DESCRIBE country;

-- leave country_id out: MySQL gives Ghana the next number, 111
INSERT INTO country (country, last_update)
VALUES ('Ghana', NOW());

-- the ID MySQL just made
SELECT LAST_INSERT_ID();

SELECT * FROM country WHERE country = 'Ghana';

-- 4. Change customer 2's name to PATTY JOHNSTON (p. 90)
SELECT customer_id, first_name, last_name FROM customer WHERE customer_id = 2;
UPDATE customer
SET first_name = 'PATTY', last_name = 'JOHNSTON'
WHERE customer_id = 2;

-- 5. Delete payment 100 (p. 92)
SELECT * FROM payment WHERE payment_id = 100;
DELETE FROM payment
WHERE payment_id = 100;

-- 6. Try a change safely: a transaction
START TRANSACTION;

UPDATE customer
SET first_name = 'TEST'
WHERE customer_id = 2;

SELECT customer_id, first_name, last_name FROM customer WHERE customer_id = 2;

ROLLBACK;

-- back to PATTY
SELECT customer_id, first_name, last_name FROM customer WHERE customer_id = 2;
