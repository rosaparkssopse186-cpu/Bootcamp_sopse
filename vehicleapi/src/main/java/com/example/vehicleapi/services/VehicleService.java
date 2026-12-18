package com.example.vehicleapi.services;

import com.example.vehicleapi.dto.VehicleRequest;
import com.example.vehicleapi.dto.VehicleResponse;
import com.example.vehicleapi.entities.Vehicle;
import com.example.vehicleapi.mappers.VehicleMapper;
import com.example.vehicleapi.repositories.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<VehicleResponse> getAllVehicles() {
        return vehicleRepository.findAll().stream()
                .map(VehicleMapper::toResponse)
                .toList();
    }

    public VehicleResponse getVehicleById(Long id) {
        return VehicleMapper.toResponse(findOrThrow(id));
    }

    public VehicleResponse createVehicle(VehicleRequest request) {
        Vehicle saved = vehicleRepository.save(VehicleMapper.toEntity(request));
        return VehicleMapper.toResponse(saved);
    }

    public VehicleResponse updateVehicle(Long id, VehicleRequest request) {
        Vehicle existing = findOrThrow(id);
        existing.setVin(request.vin());
        existing.setYear(request.year());
        existing.setMake(request.make());
        existing.setModel(request.model());
        existing.setColor(request.color());
        existing.setVehicleType(request.vehicleType());
        existing.setOdometer(request.odometer());
        existing.setPrice(request.price());
        return VehicleMapper.toResponse(vehicleRepository.save(existing));
    }

    public void deleteVehicle(Long id) {
        vehicleRepository.delete(findOrThrow(id));
    }

    private Vehicle findOrThrow(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Vehicle not found"));
    }
}