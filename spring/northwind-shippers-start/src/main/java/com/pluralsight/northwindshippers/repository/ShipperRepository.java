package com.pluralsight.northwindshippers.repository;

import com.pluralsight.northwindshippers.model.Shipper;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipperRepository extends JpaRepository<Shipper, Integer> {
}
