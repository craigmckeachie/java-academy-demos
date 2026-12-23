package com.pluralsight.sakilaapi.repository;

import com.pluralsight.sakilaapi.model.Actor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

// only the repository layer, on an empty in-memory database: never the real Sakila data
@DataJpaTest(properties = "spring.jpa.hibernate.ddl-auto=create-drop")
class ActorRepositoryTest {

    @Autowired
    private ActorRepository actorRepository;

    @Test
    void findByLastNameContainingIgnoreCase_should_findOnlyMatchingActors() {
        // arrange: the test database starts empty, so we add our own actors
        actorRepository.save(new Actor(null, "ZOE", "SMITH"));
        actorRepository.save(new Actor(null, "SAM", "BLACKSMITH"));
        actorRepository.save(new Actor(null, "ANA", "JONES"));

        // act
        List<Actor> results = actorRepository.findByLastNameContainingIgnoreCase("smith");

        // assert
        assertEquals(2, results.size());
    }
}
