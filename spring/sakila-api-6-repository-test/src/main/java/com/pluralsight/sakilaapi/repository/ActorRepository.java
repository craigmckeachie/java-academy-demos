package com.pluralsight.sakilaapi.repository;

import com.pluralsight.sakilaapi.model.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// JpaRepository<the entity, the type of its ID>: Spring writes the class for us
public interface ActorRepository extends JpaRepository<Actor, Integer> {

    // a derived query: Spring builds the SQL from the method name
    // WHERE last_name LIKE '%...%', ignoring upper and lower case
    List<Actor> findByLastNameContainingIgnoreCase(String lastName);
}
