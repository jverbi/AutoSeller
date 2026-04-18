package com.AutoSeller.Project.vehicle.domain.VehicleInfo;

import java.time.Year;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record YearOfManufacture(int yearManufacture) {
    public YearOfManufacture {
        int currentYear = Year.now().getValue();

        if (yearManufacture < 1900) {
            throw new ValidationObjectException("Manufacture year cannot be earlier than 1900");
        }
        if (yearManufacture > currentYear) {
            throw new ValidationObjectException("Manufacture year cannot be in the future");
        }
    }
}
