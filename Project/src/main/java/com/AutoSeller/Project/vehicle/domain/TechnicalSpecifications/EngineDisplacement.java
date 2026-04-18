package com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record EngineDisplacement(int cc, double liter) {
    
    private static final int MIN_CC = 50;       
    private static final int MAX_CC = 8000;     

    public EngineDisplacement {
        if (cc < MIN_CC) {
            throw new ValidationObjectException("Engine displacement cannot be less than 50cc");
        }
        if (cc > MAX_CC) {
            throw new ValidationObjectException("Engine displacement exceeds realistic limits");
        }

        liter = fromCcLiter(cc);
    }
    public static EngineDisplacement of(int cc, double liter) {
        return new EngineDisplacement(cc, 0.0);
    }

    public static double fromCcLiter(int cc){
        return cc / 1000.0;
    }
}
