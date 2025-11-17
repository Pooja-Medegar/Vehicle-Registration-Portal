package com.example.Vehicle.Registration.Portal.service;

import com.example.Vehicle.Registration.Portal.entity.Owner;
import com.example.Vehicle.Registration.Portal.entity.Vehicle;
import com.example.Vehicle.Registration.Portal.repository.OwnerRepository;
import com.example.Vehicle.Registration.Portal.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final OwnerRepository ownerRepository;   // <-- Add this

    public Vehicle saveVehicle(Vehicle vehicle) {

        Owner owner = ownerRepository.findById(vehicle.getOwner().getId())   // <-- FIX
                .orElseThrow(() -> new RuntimeException("Owner not found"));

        vehicle.setOwner(owner);
        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getAll() {
        log.info("Fetching all vehicles");
        return vehicleRepository.findAll();
    }

    public Vehicle getById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));
    }

    public void delete(Long id) {
        log.warn("Deleting vehicle with id {}", id);
        vehicleRepository.deleteById(id);
    }
}
