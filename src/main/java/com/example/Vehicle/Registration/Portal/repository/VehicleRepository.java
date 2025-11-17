package com.example.Vehicle.Registration.Portal.repository;

import com.example.Vehicle.Registration.Portal.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}
