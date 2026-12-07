-- BETWEEN, LIKE, NULL, DISTINCT and comments (Workbook 7a, Section 2-1, pp. 39-47)
USE sakila;

-- 1. Which films run from 89 to 91 minutes? (p. 40)
-- 17 rows: BETWEEN includes 89 and 91
SELECT film_id, title, length
FROM film
WHERE length BETWEEN 89 AND 91
ORDER BY title;

-- 2. Which film titles start with "Theory"? (p. 42)
-- 1 row: THEORY MERMAID
SELECT film_id, title, rating
FROM film
WHERE title LIKE 'Theory%';

-- 3. Which films have "sec" anywhere in their title? (p. 42)
-- 8 rows
SELECT film_id, title, rating
FROM film
WHERE title LIKE '%sec%'
ORDER BY title;

-- 4. Which films have no original_language_id? (p. 44)
-- all 1000: none of the films has one
SELECT film_id, title
FROM film
WHERE original_language_id IS NULL;

-- 5. Which films do have one? (p. 44)
-- 0 rows
SELECT film_id, title
FROM film
WHERE original_language_id IS NOT NULL;

-- 6. What different prices do we rent films for? (p. 46)
-- 3 rows: 0.99, 4.99, 2.99
SELECT DISTINCT rental_rate
FROM film;
