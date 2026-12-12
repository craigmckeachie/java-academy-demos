package com.pluralsight.northwindshippers.controller;

import com.pluralsight.northwindshippers.model.Shipper;
import com.pluralsight.northwindshippers.repository.ShipperRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/shippers")
public class ShipperController {

    private final ShipperRepository shipperRepository;

    public ShipperController(ShipperRepository shipperRepository) {
        this.shipperRepository = shipperRepository;
    }

    // GET /api/shippers
    @GetMapping
    public List<Shipper> getAllShippers() {
        return shipperRepository.findAll();
    }
}
