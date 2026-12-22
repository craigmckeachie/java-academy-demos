-- Run this once, before you start the app.
-- It gives film_actor its own ID column, like every other table in this project.
-- Running the Sakila schema and data scripts again puts the original table back.
ALTER TABLE sakila.film_actor
  DROP PRIMARY KEY,
  ADD COLUMN film_actor_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY FIRST,
  ADD UNIQUE KEY uq_film_actor (actor_id, film_id);
