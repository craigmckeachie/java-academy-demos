package com.pluralsight.sakilaapi.repository;

import com.pluralsight.sakilaapi.model.FilmActor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FilmActorRepository extends JpaRepository<FilmActor, Integer> {

    List<FilmActor> findByActorId(int actorId);
}
