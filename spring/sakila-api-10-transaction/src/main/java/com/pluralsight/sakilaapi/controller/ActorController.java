package com.pluralsight.sakilaapi.controller;

import com.pluralsight.sakilaapi.exception.InvalidActorException;
import com.pluralsight.sakilaapi.model.Actor;
import com.pluralsight.sakilaapi.model.ActorWithFilms;
import com.pluralsight.sakilaapi.model.FilmActor;
import com.pluralsight.sakilaapi.service.ActorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

    // GET /api/actors/search?name=berg → every actor whose last name contains "berg"
    @GetMapping("/search")
    public List<Actor> searchActors(@RequestParam String name) {
        return actorService.searchByName(name);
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

    // POST /api/actors → 201 Created and the new actor; a missing name → 400 Bad Request
    @PostMapping
    public ResponseEntity<Actor> addActor(@RequestBody Actor actor) {
        try {
            Actor savedActor = actorService.addActor(actor);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedActor);
        } catch (InvalidActorException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET /api/actors/1/films → that actor's film_actor rows
    @GetMapping("/{id}/films")
    public List<FilmActor> getFilmsByActor(@PathVariable int id) {
        return actorService.getFilmsByActor(id);
    }

    // POST /api/actors/with-films → 201: a new actor and their films, saved together
    @PostMapping("/with-films")
    public ResponseEntity<Actor> addActorWithFilms(@RequestBody ActorWithFilms request) {
        Actor savedActor = actorService.addActorWithFilms(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedActor);
    }

    // PUT /api/actors/201 → 200 and the changed actor; PUT /api/actors/9999 → 404
    @PutMapping("/{id}")
    public ResponseEntity<Actor> updateActor(@PathVariable int id, @RequestBody Actor actor) {
        if (!actorService.actorExists(id)) {
            return ResponseEntity.notFound().build();
        }
        Actor updatedActor = actorService.updateActor(id, actor);
        return ResponseEntity.ok(updatedActor);
    }

    // DELETE /api/actors/201 → 204 No Content; DELETE /api/actors/9999 → 404
    // only an admin gets in: no token → 401, a user's token → 403
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteActor(@PathVariable int id) {
        if (!actorService.actorExists(id)) {
            return ResponseEntity.notFound().build();
        }
        actorService.deleteActor(id);
        return ResponseEntity.noContent().build();
    }
}
