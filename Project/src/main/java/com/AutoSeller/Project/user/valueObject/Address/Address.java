package com.AutoSeller.Project.user.valueObject.Address;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Address(
    Province province,
    String city,
    String zipCode,
    String street,
    String numberStreet,
    int flat, // 0 para Bajos/Casas
    String door
) {

    public Address {
        // 1. validaciones
        ValueObjectValidation.validateNotNull(province, "Province cannot be null");
        ValueObjectValidation.validateNotEmpty(city, "City cannot be empty");
        ValueObjectValidation.validateNotEmpty(street, "Street cannot be empty");
        ValueObjectValidation.validateNotEmpty(numberStreet, "Street number is required");
        
        // 2. Validación de Código Postal 
        ValueObjectValidation.validateNotNull(zipCode, "ZipCode cannot be null");
        if (!zipCode.matches("\\d{5}")) {
            throw new ValidationObjectException("ZipCode must be exactly 5 digits");
        }

        
        // Permitimos que flat sea 0 (Bajo) 
        if (flat < 0) { 
            throw new ValidationObjectException("Flat cannot be negative"); 
        }
        
        // Si door viene nulo, se guardamos como vacío para evitar NullPointerException 
        door = (door == null) ? "" : door.trim();
    }
}
