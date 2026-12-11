package com.pluralsight.sakilaapi.controller;

import com.pluralsight.sakilaapi.model.Actor;
import com.pluralsight.sakilaapi.repository.ActorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/actors")
public class ActorController {

    private final ActorRepository actorRepository;

    public ActorController(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    // GET /api/actors
    @GetMapping
    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }

    // GET /api/actors/2 → 200 and the actor; GET /api/actors/9999 → 404
    @GetMapping("/{id}")
    public ResponseEntity<Actor> getActorById(@PathVariable int id) {
        // an Optional is a box that holds one actor, or is empty
        Optional<Actor> actor = actorRepository.findById(id);

        if (actor.isPresent()) {
            return ResponseEntity.ok(actor.get());
        }
        return ResponseEntity.notFound().build();
    }
}
