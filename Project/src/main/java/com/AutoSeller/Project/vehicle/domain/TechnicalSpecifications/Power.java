package com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Power(int cv, double kw) {
    
    private static final double MIN_KW = 1;
    private static final double MAX_KW = 1500; 

    public Power {
        if (cv < MIN_KW) {
            throw new ValidationObjectException("Power cannot be less than 1 kW");
        }
        if (cv > MAX_KW) {
            throw new ValidationObjectException("Power exceeds realistic limits");
        }

        kw = fromHorsePower(cv);
    }

    public static Power of(int cv, double kw) {
        return new Power(cv, 0.0);
    }

    public static double fromHorsePower(int cv) {
        double kw = cv * 0.73549875;
        return kw;
    }
}
