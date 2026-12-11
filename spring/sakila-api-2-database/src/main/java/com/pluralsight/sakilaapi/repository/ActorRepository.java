package com.pluralsight.sakilaapi.repository;

import com.pluralsight.sakilaapi.model.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<the entity, the type of its ID>: Spring writes the class for us
public interface ActorRepository extends JpaRepository<Actor, Integer> {
}
