package com.pluralsight.sakilaapi.controller;

import com.pluralsight.sakilaapi.model.Actor;
import com.pluralsight.sakilaapi.service.ActorService;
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

    // the controller asks for the service now, not the repository
    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    // GET /api/actors
    @GetMapping
    public List<Actor> getAllActors() {
        return actorService.getAllActors();
    }

    // GET /api/actors/2 → 200 and the actor; GET /api/actors/9999 → 404
    @GetMapping("/{id}")
    public ResponseEntity<Actor> getActorById(@PathVariable int id) {
        Optional<Actor> actor = actorService.getActorById(id);

        if (actor.isPresent()) {
            return ResponseEntity.ok(actor.get());
        }
        return ResponseEntity.notFound().build();
    }
}
