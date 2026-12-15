package com.pluralsight.sakilaapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

// one row of film_actor: this actor is in this film
@Entity
@Table(name = "film_actor")
@IdClass(FilmActorId.class)
public class FilmActor {

    // no @GeneratedValue: we set both IDs ourselves
    @Id
    private Integer actorId;      // column actor_id

    @Id
    private Integer filmId;       // column film_id

    public FilmActor() {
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
