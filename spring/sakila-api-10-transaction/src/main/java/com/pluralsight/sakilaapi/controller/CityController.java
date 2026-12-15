package com.pluralsight.sakilaapi.controller;

import com.pluralsight.sakilaapi.model.City;
import com.pluralsight.sakilaapi.service.CityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cities")
public class CityController {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    // GET /api/cities → all 600 cities, each with its country
    @GetMapping
    public List<City> getAllCities() {
        return cityService.getAllCities();
    }

    // GET /api/cities/search?country=Canada → the 7 cities in Canada
    @GetMapping("/search")
    public List<City> searchByCountry(@RequestParam String country) {
        return cityService.getCitiesByCountry(country);
    }

    // GET /api/cities/300 → Lethbridge
    @GetMapping("/{id}")
    public ResponseEntity<City> getCityById(@PathVariable int id) {
        Optional<City> city = cityService.getCityById(id);

        if (city.isPresent()) {
            return ResponseEntity.ok(city.get());
        }
        return ResponseEntity.notFound().build();
    }
}
