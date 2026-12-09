-- INSERT, UPDATE and DELETE (Workbook 7a, Section 5-1, pp. 87-92)
-- These change Sakila's data. To undo everything, run sakila-schema.sql and sakila-data.sql again.
USE sakila;

-- 1. Add Zimbabwe to the country table (p. 88)
INSERT INTO country (country_id, country, last_update)
-- TODO: VALUES

-- 2. Check it's there
SELECT * FROM country WHERE country_id = 110;

-- 3. Let MySQL pick the ID (auto_increment)
DESCRIBE country;

INSERT INTO country (country, last_update)
-- TODO: VALUES, without a country_id

SELECT LAST_INSERT_ID();

SELECT * FROM country WHERE country = 'Ghana';

-- 4. Change customer 2's name to PATTY JOHNSTON (p. 90)
SELECT customer_id, first_name, last_name FROM customer WHERE customer_id = 2;
UPDATE customer
-- TODO: SET and WHERE

-- 5. Delete payment 100 (p. 92)
SELECT * FROM payment WHERE payment_id = 100;
DELETE FROM payment
-- TODO: WHERE

-- 6. Try a change safely: a transaction
-- TODO: START TRANSACTION

UPDATE customer
SET first_name = 'TEST'
WHERE customer_id = 2;

SELECT customer_id, first_name, last_name FROM customer WHERE customer_id = 2;

-- TODO: ROLLBACK

SELECT customer_id, first_name, last_name FROM customer WHERE customer_id = 2;
