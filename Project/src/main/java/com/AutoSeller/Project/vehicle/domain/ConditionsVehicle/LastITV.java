package com.AutoSeller.Project.vehicle.domain.ConditionsVehicle;

import java.time.Year;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record LastITV(
    int month,
    int year
) {
    private static final int currentYear = Year.now().getValue();
    
    public LastITV{
        

        if(month < 0 || month > 12){
            throw new ValidationObjectException("The month must be greater than 0 and less than 12");
        }
        if (year < 1900) {
            throw new ValidationObjectException("Year year cannot be earlier than 1900");
        }
        if (year > currentYear) {
            throw new ValidationObjectException("Year year cannot be in the future");
        }
    }
    
}
