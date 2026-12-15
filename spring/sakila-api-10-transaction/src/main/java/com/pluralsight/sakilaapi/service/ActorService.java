package com.pluralsight.sakilaapi.service;

import com.pluralsight.sakilaapi.exception.InvalidActorException;
import com.pluralsight.sakilaapi.model.Actor;
import com.pluralsight.sakilaapi.model.ActorWithFilms;
import com.pluralsight.sakilaapi.model.FilmActor;
import com.pluralsight.sakilaapi.repository.ActorRepository;
import com.pluralsight.sakilaapi.repository.FilmActorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

// the layer between the controller and the repository: the app's rules go here
@Service
public class ActorService {

    private final ActorRepository actorRepository;
    private final FilmActorRepository filmActorRepository;

    public ActorService(ActorRepository actorRepository, FilmActorRepository filmActorRepository) {
        this.actorRepository = actorRepository;
        this.filmActorRepository = filmActorRepository;
    }

    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }

    public Optional<Actor> getActorById(int id) {
        return actorRepository.findById(id);
    }

    // save() with no ID: INSERT, and the database picks the new ID
    public Actor addActor(Actor actor) {
        // the rule: a new actor needs a first and a last name
        if (isMissing(actor.getFirstName()) || isMissing(actor.getLastName())) {
            throw new InvalidActorException("An actor needs a first and a last name");
        }
        return actorRepository.save(actor);
    }

    // missing = not sent at all (null), or only spaces
    private boolean isMissing(String name) {
        return name == null || name.isBlank();
    }

    // one actor row, then one film_actor row per film: all of them, or none (@Transactional)
    @Transactional
    public Actor addActorWithFilms(ActorWithFilms request) {
        Actor actor = new Actor();
        actor.setFirstName(request.getFirstName());
        actor.setLastName(request.getLastName());
        Actor savedActor = addActor(actor);

        for (Integer filmId : request.getFilmIds()) {
            FilmActor filmActor = new FilmActor();
            filmActor.setActorId(savedActor.getActorId());
            filmActor.setFilmId(filmId);
            filmActorRepository.save(filmActor);
        }
        return savedActor;
    }

    public List<FilmActor> getFilmsByActor(int actorId) {
        return filmActorRepository.findByActorId(actorId);
    }

    public boolean actorExists(int id) {
        return actorRepository.existsById(id);
    }

    // save() with an ID that exists: UPDATE that row
    public Actor updateActor(int id, Actor actor) {
        actor.setActorId(id);
        return actorRepository.save(actor);
    }

    public void deleteActor(int id) {
        actorRepository.deleteById(id);
    }

    public List<Actor> searchByName(String name) {
        return actorRepository.findByLastNameContainingIgnoreCase(name);
    }
}
