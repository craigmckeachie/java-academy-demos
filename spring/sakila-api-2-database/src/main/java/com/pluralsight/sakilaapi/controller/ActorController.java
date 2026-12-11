package com.pluralsight.sakilaapi.controller;

import com.pluralsight.sakilaapi.model.Actor;
import com.pluralsight.sakilaapi.repository.ActorRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/actors")
public class ActorController {

    // no more list: the actors come from the database
    private final ActorRepository actorRepository;

    // Spring hands us the repository
    public ActorController(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    // GET /api/actors
    @GetMapping
    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }

    // GET /api/actors/2
    @GetMapping("/{id}")
    public Actor getActorById(@PathVariable int id) {
        // not found: an empty response for now (after lunch: a proper 404)
        return actorRepository.findById(id).orElse(null);
    }
}
