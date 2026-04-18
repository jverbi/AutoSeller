package com.AutoSeller.Project.vehicle.domain.VehicleInfo;

import java.util.regex.Pattern;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record LicensePlate(String licensePlate) {
    
    // Formato matrícula española desde 2000
    private static final Pattern PLATE_PATTERN = Pattern.compile("^[0-9]{4}[^AEIOUÑaeiouñ]{3}$");

    public LicensePlate {
        if (licensePlate == null || licensePlate.isBlank()) {
            throw new ValidationObjectException("License plate cannot be null or blank");
        }

        licensePlate = licensePlate.replace(" ", "").toUpperCase();

        if (!PLATE_PATTERN.matcher(licensePlate).matches()) {
            throw new ValidationObjectException("Invalid Spanish license plate format");
        }
    }

    public static LicensePlate of(String plate) {
        return new LicensePlate(plate);
    }
}
