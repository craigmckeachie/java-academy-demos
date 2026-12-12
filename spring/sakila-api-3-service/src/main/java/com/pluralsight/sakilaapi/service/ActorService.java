package com.pluralsight.sakilaapi.service;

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
}
