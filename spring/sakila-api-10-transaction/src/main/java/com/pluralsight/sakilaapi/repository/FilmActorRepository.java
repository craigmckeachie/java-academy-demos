package com.pluralsight.sakilaapi.repository;

import com.pluralsight.sakilaapi.model.FilmActor;
import com.pluralsight.sakilaapi.model.FilmActorId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// the second type is the ID's type: here, the key class
public interface FilmActorRepository extends JpaRepository<FilmActor, FilmActorId> {

    List<FilmActor> findByActorId(int actorId);
}
