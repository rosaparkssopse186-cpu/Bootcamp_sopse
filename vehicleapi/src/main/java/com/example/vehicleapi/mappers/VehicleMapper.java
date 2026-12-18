package com.example.vehicleapi.mappers;

import com.example.vehicleapi.dto.VehicleRequest;
import com.example.vehicleapi.dto.VehicleResponse;
import com.example.vehicleapi.entities.Vehicle;

public class VehicleMapper {

    private VehicleMapper() {
    }

    public static Vehicle toEntity(VehicleRequest request) {
        Vehicle vehicle = new Vehicle();
        vehicle.setVin(request.vin());
        vehicle.setYear(request.year());
        vehicle.setMake(request.make());
        vehicle.setModel(request.model());
        vehicle.setColor(request.color());
        vehicle.setVehicleType(request.vehicleType());
        vehicle.setOdometer(request.odometer());
        vehicle.setPrice(request.price());
        return vehicle;
    }

    public static VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getVin(),
                vehicle.getYear(),
                vehicle.getMake(),
                vehicle.getModel(),
                vehicle.getColor(),
                vehicle.getVehicleType(),
                vehicle.getOdometer(),
                vehicle.getPrice()
        );
    }
}