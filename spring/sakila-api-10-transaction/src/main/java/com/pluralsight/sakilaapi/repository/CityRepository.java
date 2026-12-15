package com.pluralsight.sakilaapi.repository;

import com.pluralsight.sakilaapi.model.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Integer> {

    // City → country → name: Spring follows the relationship and writes the join
    List<City> findByCountryName(String countryName);

    // one query: every city with its country, joined in the database (no N+1)
    @Query("SELECT c FROM City c LEFT JOIN FETCH c.country")
    List<City> findAllWithCountry();
}
