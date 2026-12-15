package com.pluralsight.sakilaapi.model;

import java.util.Objects;

// film_actor's primary key is two columns together, so the key needs its own small class
public class FilmActorId {

    private Integer actorId;
    private Integer filmId;

    public FilmActorId() {
    }

    // two keys are equal when both IDs are (IntelliJ wrote equals and hashCode)
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FilmActorId that = (FilmActorId) o;
        return Objects.equals(actorId, that.actorId) && Objects.equals(filmId, that.filmId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actorId, filmId);
    }
}
