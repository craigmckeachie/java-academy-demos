-- GROUP BY, AS and HAVING (Workbook 7a, Section 3-2, pp. 60-65)
USE sakila;

-- 1. How many films are there of each rating? (p. 60)
-- 5 rows: one per rating
SELECT rating, COUNT(*)
FROM film
GROUP BY rating;

-- 2. The average rental rate for each rating (p. 61)
SELECT rating, AVG(rental_rate)
FROM film
GROUP BY rating;

-- 3. The same, named avg_rate, cheapest first (p. 63)
-- G first, PG last
SELECT rating, AVG(rental_rate) AS avg_rate
FROM film
GROUP BY rating
ORDER BY avg_rate;

-- 4. Only the ratings with at least 200 films (p. 65)
-- 2 rows: NC-17 (210) and PG-13 (223)
SELECT rating, COUNT(*)
FROM film
GROUP BY rating
HAVING COUNT(*) >= 200
ORDER BY rating;
