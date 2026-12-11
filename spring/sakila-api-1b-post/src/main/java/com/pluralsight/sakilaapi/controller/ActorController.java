package com.pluralsight.sakilaapi.controller;

import com.pluralsight.sakilaapi.model.Actor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/actors")
public class ActorController {

    // For now the actors live in a list in memory. Monday they come from Sakila.
    private final List<Actor> actors = new ArrayList<>();

    public ActorController() {
        actors.add(new Actor(1, "PENELOPE", "GUINESS"));
        actors.add(new Actor(2, "NICK", "WAHLBERG"));
        actors.add(new Actor(3, "ED", "CHASE"));
    }

    // GET /api/actors
    @GetMapping
    public List<Actor> getAllActors() {
        return actors;
    }

    // GET /api/actors/2
    @GetMapping("/{id}")
    public Actor getActorById(@PathVariable int id) {
        for (Actor actor : actors) {
            if (actor.getActorId() == id) {
                return actor;
            }
        }
        // not found: an empty response for now (Monday: a proper 404)
        return null;
    }

    // POST /api/actors, with an actor as JSON in the body
    @PostMapping
    public Actor addActor(@RequestBody Actor actor) {
        actor.setActorId(actors.size() + 1);
        actors.add(actor);
        return actor;
    }
}
