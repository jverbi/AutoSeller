package com.AutoSeller.Project.vehicle.domain.VehicleInfo;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Price(BigDecimal price) {

    private static final BigDecimal MIN_PRICE = new BigDecimal("1.00");

    public Price {
        if (price == null) {
            throw new ValidationObjectException("Price cannot be null");
        }

        // Normalizar escala
        price = price.setScale(2, RoundingMode.HALF_UP);

        if (price.compareTo(MIN_PRICE) < 0) {
            throw new ValidationObjectException("Price must be at least 1.00");
        }
    }

    public static Price of(BigDecimal amount) {
        return new Price(amount);
    }

    public static Price of(double amount) {
        return new Price(BigDecimal.valueOf(amount));
    }

    public static Price of(String amount) {
        try {
            return new Price(new BigDecimal(amount));
        } catch (NumberFormatException e) {
            throw new ValidationObjectException("Invalid price format: " + amount);
        }
    }
    
}
