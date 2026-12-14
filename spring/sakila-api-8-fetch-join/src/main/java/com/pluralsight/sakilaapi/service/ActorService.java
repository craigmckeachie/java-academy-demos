package com.pluralsight.sakilaapi.service;

import com.pluralsight.sakilaapi.exception.InvalidActorException;
import com.pluralsight.sakilaapi.model.Actor;
import com.pluralsight.sakilaapi.repository.ActorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// the layer between the controller and the repository: the app's rules go here
@Service
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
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
