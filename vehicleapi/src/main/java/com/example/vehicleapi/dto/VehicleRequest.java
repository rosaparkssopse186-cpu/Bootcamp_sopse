
package com.example.vehicleapi.dto;

import com.example.vehicleapi.entities.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record VehicleRequest(

        @NotBlank String vin,

        int year,
        @NotBlank String make,

        @NotBlank String model,

        String color,

        @NotNull VehicleType vehicleType,

        @PositiveOrZero int odometer,

        @NotNull @PositiveOrZero BigDecimal price

) {
}
