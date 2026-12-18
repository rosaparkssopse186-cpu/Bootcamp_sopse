
package com.example.vehicleapi.dto;

import com.example.vehicleapi.entities.VehicleType;
import java.math.BigDecimal;

public record VehicleResponse(

        Long id,
        String vin,
        int year,
        String make,
        String model,
        String color,
        VehicleType vehicleType,
        int odometer,
        BigDecimal price

) {
}