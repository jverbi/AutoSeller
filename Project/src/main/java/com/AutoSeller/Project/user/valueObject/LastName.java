package com.AutoSeller.Project.user.valueObject;

import java.util.regex.Pattern;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record LastName(String lastName) {

    private static final Pattern LAST_NAME_PATTERN = Pattern.compile("^[^0-9@$!%*?&]+$");

    public LastName {
        if (lastName == null || lastName.isBlank()) {
            throw new ValidationObjectException("Last name cannot be null or blank");
        }

        if (lastName.length() < 2 || lastName.length() > 50) {
            throw new ValidationObjectException("Last name must be between 2 and 50 characters");
        }

        if (!LAST_NAME_PATTERN.matcher(lastName).matches()) {
            throw new ValidationObjectException("Last name cannot contain numbers or special characters");
        }

        String[] lastNameCharacter = lastName.trim().split("\\s+");
        StringBuilder formattedLastName = new StringBuilder();
        for (String character : lastNameCharacter){
            if(character.length() > 0){
                String primeraLetra = character.substring(0, 1).toUpperCase();
                String restoDeLetras = character.substring(1).toLowerCase();

                formattedLastName.append(primeraLetra).append(restoDeLetras).append(" ");
            }
        }

        lastName = formattedLastName.toString().trim();

    }
    
}
