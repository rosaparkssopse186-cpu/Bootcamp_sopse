package com.example.vehicleapi.repositories;

import com.example.vehicleapi.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

}

