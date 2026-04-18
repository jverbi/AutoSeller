package com.AutoSeller.Project.user.seller.domain.valueObjectSeller;

import java.util.regex.Pattern;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record CompanyName(TypeSeller typeSeller, String name) {
    
    private static final Pattern VALID_NAME_PATTERN = Pattern.compile("^[a-zA-Z0-9&.,\\s]+$");

     public CompanyName {
        
        if(typeSeller.equals(TypeSeller.INDIVIDUAL)){
            name = null; // Para vendedores individuales, el nombre de la empresa no es aplicable
        }
        else{
            if (name == null || name.isBlank()) {
            throw new ValidationObjectException("Company name cannot be null or blank");
            }
            if (name.length() < 2 || name.length() > 100) {
                throw new ValidationObjectException("Company name must be between 2 and 100 characters");
            }
            if (!VALID_NAME_PATTERN.matcher(name).matches()) {
                throw new ValidationObjectException("Company name contains invalid characters");
            }
        }
        
    }

}
