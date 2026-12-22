package com.pluralsight.sakilaapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// one row of film_actor: this actor is in this film
@Entity
@Table(name = "film_actor")
public class FilmActor {

    // our own column, added by database/add-film-actor-id.sql
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer filmActorId;  // column film_actor_id

    private Integer actorId;      // column actor_id
    private Integer filmId;       // column film_id

    public FilmActor() {
    }

    public Integer getFilmActorId() {
        return filmActorId;
    }

    public void setFilmActorId(Integer filmActorId) {
        this.filmActorId = filmActorId;
    }

    public Integer getActorId() {
        return actorId;
    }

    public void setActorId(Integer actorId) {
        this.actorId = actorId;
    }

    public Integer getFilmId() {
        return filmId;
    }

    public void setFilmId(Integer filmId) {
        this.filmId = filmId;
    }
}
