-- Aggregate functions (Workbook 7a, Section 3-1, pp. 54-57)
USE sakila;

-- 1. How many films are in the film table? (p. 54)
-- 1000
SELECT COUNT(*)
FROM film;

-- 2. How many different ratings are there? (p. 54)
-- 5
SELECT COUNT(DISTINCT rating)
FROM film;

-- 3. How long would it take to watch every film, in minutes? (p. 55)
-- 115272
SELECT SUM(length)
FROM film;

-- 4. What's the average rental rate of a G-rated film? (p. 56)
-- 2.888876
SELECT AVG(rental_rate)
FROM film
WHERE rating = 'G';

-- 5. How short is the shortest film? The longest? (p. 57)
-- 46 and 185
SELECT MIN(length), MAX(length)
FROM film;
