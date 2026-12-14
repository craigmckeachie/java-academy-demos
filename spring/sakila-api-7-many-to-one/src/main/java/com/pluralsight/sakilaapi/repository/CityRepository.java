package com.pluralsight.sakilaapi.repository;

import com.pluralsight.sakilaapi.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Integer> {

    // City → country → name: Spring follows the relationship and writes the join
    List<City> findByCountryName(String countryName);
}
