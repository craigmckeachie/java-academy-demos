package com.pluralsight.sakilaapi.model;

import java.util.List;

// not an entity, so no table: it only holds the JSON body of POST /api/actors/with-films
public class ActorWithFilms {

    private String firstName;
    private String lastName;
    private List<Integer> filmIds;

    public ActorWithFilms() {
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<Integer> getFilmIds() {
        return filmIds;
    }

    public void setFilmIds(List<Integer> filmIds) {
        this.filmIds = filmIds;
    }
}
