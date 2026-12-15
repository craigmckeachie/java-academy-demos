package com.pluralsight.sakilaapi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

// a lazy country is a Hibernate placeholder until it loads: leave its extra field out of the JSON
@JsonIgnoreProperties("hibernateLazyInitializer")
@Entity
public class Country {

    @Id
    private Integer countryId;    // column country_id

    @Column(name = "country")
    private String name;          // the column is called country, but name reads better in Java

    public Country() {
    }

    public Integer getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
