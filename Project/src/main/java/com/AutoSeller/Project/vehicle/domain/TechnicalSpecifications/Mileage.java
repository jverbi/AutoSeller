package com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Mileage(int mileage) {
    
     private static final int MAX_MILEAGE = 1_500_000; // límite razonable

    public Mileage {
        if (mileage < 0) {
            throw new ValidationObjectException("Mileage cannot be negative");
        }
        if (mileage > MAX_MILEAGE) {
            throw new ValidationObjectException("Mileage exceeds realistic limits");
        }
    }

    public static Mileage of(int km) {
        return new Mileage(km);
    }
}
