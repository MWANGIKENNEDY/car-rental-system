package com.carrental.car_rental_ms.repository;

import com.carrental.car_rental_ms.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByAvailabilityStatus(Vehicle.AvailabilityStatus status);
}

