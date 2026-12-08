-- BETWEEN, LIKE, NULL, DISTINCT and comments (Workbook 7a, Section 2-1, pp. 39-47)
USE sakila;

-- 1. Which films run from 89 to 91 minutes? (p. 40)
SELECT film_id, title, length
FROM film
-- TODO: WHERE and ORDER BY

-- 2. Which film titles start with "Theory"? (p. 42)
SELECT film_id, title, rating
FROM film
-- TODO: WHERE

-- 3. Which films have "sec" anywhere in their title? (p. 42)
SELECT film_id, title, rating
FROM film
WHERE title LIKE '%sec%'
ORDER BY title;

-- 4. Which films have no original_language_id? (p. 44)
SELECT film_id, title
FROM film
-- TODO: WHERE

-- 5. Which films do have one? (p. 44)
SELECT film_id, title
FROM film
WHERE original_language_id IS NOT NULL;

-- 6. What different prices do we rent films for? (p. 46)
SELECT rental_rate
FROM film;
