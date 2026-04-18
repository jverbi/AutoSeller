package com.AutoSeller.Project.vehicle.app.Dto.TechnicalSpecification;

import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.*;
import jakarta.validation.constraints.*;

public record TechnicalSpecificationDto(
    @Min(value = 0, message = "Mileage cannot be negative")
    int mileage,

    @NotNull(message = "Fuel type is required")
    FuelTypeEnum fuelType,

    @NotNull(message = "Transmission is required")
    TransmissionEnum transmission,

    @Positive(message = "Power must be positive")
    int power,

    @Positive(message = "Displacement must be positive")
    int displacement,

    @NotNull(message = "Traction is required")
    TractionEnum traction,

    @NotNull(message = "Motor type is required")
    MotorTypeEnum motorType
) {}
