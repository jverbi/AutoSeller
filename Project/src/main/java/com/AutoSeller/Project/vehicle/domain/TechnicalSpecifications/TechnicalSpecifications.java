package com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record TechnicalSpecifications(
    Mileage mileage,
    FuelTypeEnum fuelType,
    TransmissionEnum transmission,
    Power power,
    EngineDisplacement displacement,
    TractionEnum traction,
    MotorTypeEnum motorType
) {
    public TechnicalSpecifications{
        if (mileage == null) throw new ValidationObjectException("mileage cannot be null");
        if (fuelType == null) throw new ValidationObjectException("Fuel Type cannot be null");
        if (transmission == null) throw new ValidationObjectException("Transmission cannot be null");
        if (power == null) throw new ValidationObjectException("power(Cv) cannot be null");
        if (displacement == null) throw new ValidationObjectException("Displacement type cannot be null");
        if (traction == null) throw new ValidationObjectException("Traction plate cannot be null");
        if (motorType == null) throw new ValidationObjectException("Motor Type cannot be null");
    }
}
