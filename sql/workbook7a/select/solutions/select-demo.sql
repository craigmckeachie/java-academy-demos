-- SELECT, ORDER BY and WHERE (Workbook 7a, Section 2-1, pp. 30-38)
-- Run one query at a time: click inside it, then Cmd+Shift+Enter / Ctrl+Shift+Enter.
USE sakila;

-- 1. What are the titles of the films we sell, and their ratings? (p. 30)
-- 1000 rows
SELECT title, rating
FROM film;

-- 2. What are the categories of films we carry? Every column. (p. 31)
-- 16 rows
SELECT *
FROM category;

-- 3. The films, shortest first (p. 34)
-- the shortest run 46 minutes
SELECT film_id, title, length
FROM film
ORDER BY length;

-- 4. The films, longest first. Same length? Lower film_id first. (p. 35)
-- the longest run 185 minutes
SELECT film_id, title, length
FROM film
ORDER BY length DESC, film_id;

-- 5. Which films are rated PG? (p. 37)
-- 194 rows
SELECT film_id, title, rating
FROM film
WHERE rating = 'PG';

-- 6. PG films from 90 to 120 minutes long, longest first.
--    Same length? Alphabetical by title. (p. 38)
-- 50 rows
SELECT film_id, title, rating, length
FROM film
WHERE rating = 'PG' AND (length >= 90 AND length <= 120)
ORDER BY length DESC, title;
