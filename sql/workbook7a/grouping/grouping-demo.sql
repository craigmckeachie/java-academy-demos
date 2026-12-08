-- GROUP BY, AS and HAVING (Workbook 7a, Section 3-2, pp. 60-65)
USE sakila;

-- 1. How many films are there of each rating? (p. 60)
SELECT rating, COUNT(*)
FROM film
-- TODO: GROUP BY

-- 2. The average rental rate for each rating (p. 61)
SELECT rating, AVG(rental_rate)
FROM film
GROUP BY rating;

-- 3. The same, named avg_rate, cheapest first (p. 63)
SELECT rating, AVG(rental_rate)
FROM film
GROUP BY rating
-- TODO: AS and ORDER BY

-- 4. Only the ratings with at least 200 films (p. 65)
SELECT rating, COUNT(*)
FROM film
GROUP BY rating
-- TODO: HAVING
