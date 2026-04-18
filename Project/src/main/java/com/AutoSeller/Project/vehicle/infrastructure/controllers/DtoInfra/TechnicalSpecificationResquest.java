package com.AutoSeller.Project.vehicle.infrastructure.controllers.DtoInfra;

import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.FuelTypeEnum;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.MotorTypeEnum;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.TractionEnum;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.TransmissionEnum;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TechnicalSpecificationResquest(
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