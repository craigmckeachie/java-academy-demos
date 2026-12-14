package com.pluralsight.sakilaapi.service;

import com.pluralsight.sakilaapi.model.City;
import com.pluralsight.sakilaapi.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CityService {

    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public List<City> getAllCities() {
        return cityRepository.findAllWithCountry();
    }

    public Optional<City> getCityById(int id) {
        return cityRepository.findById(id);
    }

    public List<City> getCitiesByCountry(String countryName) {
        return cityRepository.findByCountryName(countryName);
    }
}
