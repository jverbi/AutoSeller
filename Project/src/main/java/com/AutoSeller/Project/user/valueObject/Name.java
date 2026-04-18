package com.AutoSeller.Project.user.valueObject;

import java.util.regex.Pattern;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Name(String name) {

    private static final Pattern NAME_PATTERN = Pattern.compile("^[^0-9@$!%*?&]+$");

    public Name {
        if (name == null || name.isBlank()) {
            throw new ValidationObjectException("Name cannot be null or blank");
        }

        if (name.length() < 2 || name.length() > 50) {
            throw new ValidationObjectException("Name must be between 2 and 50 characters");
        }

        if (!NAME_PATTERN.matcher(name).matches()) {
            throw new ValidationObjectException("Name cannot contain numbers or special characters");
        }

        name = getName(name);
    }

    // Método para formatear el nombre con la primera letra en mayúscula y el resto en minúscula
    private static String getName(String name) {
        String[] nameCharacter = name.trim().split("\\s+");
        StringBuilder formattedName = new StringBuilder();
        for (String character : nameCharacter){
            
            if(character.length() > 0){
                String primeraLetra = character.substring(0, 1).toUpperCase();
                String restoDeLetras = character.substring(1).toLowerCase();

                formattedName.append(primeraLetra).append(restoDeLetras).append(" ");
            }
        }

        return formattedName.toString().trim();
    }

}