package com.AutoSeller.Project.user.valueObject;

import java.util.regex.Pattern;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Identification(IdentificationTypeEnum type, String number) {

    private static final Pattern PASSPORT_PATTERN = Pattern.compile("^[A-Z]{3}[0-9]{6}$");
    private static final Pattern DNI_PATTERN = Pattern.compile("^[0-9]{8}[A-Z]$");
    private static final Pattern NIE_PATTERN = Pattern.compile("^[XYZ][0-9]{7}[A-Z]$");

    public Identification {
        if (type == null) {
            throw new ValidationObjectException("Identification type cannot be null");
        }
        if (number == null || number.isBlank()) {
            throw new ValidationObjectException("Identification number cannot be null or blank");
        }

        
        number = number.toUpperCase().trim();

        validateIdentification(type, number);
    }

    private void validateIdentification(IdentificationTypeEnum type, String number) {
        switch (type) {
            case PASSPORT:
                if (!PASSPORT_PATTERN.matcher(number).matches()) {
                    throw new ValidationObjectException("Invalid passport number format");
                }
                break;
            case DNI:
                if (!DNI_PATTERN.matcher(number).matches()) {
                    throw new ValidationObjectException("Invalid DNI number format");
                }
                break;
            case NIE:
                if (!NIE_PATTERN.matcher(number).matches()) {
                    throw new ValidationObjectException("Invalid NIE number format");
                }
                break;
            default:
                throw new ValidationObjectException("Unsupported identification type: " + type);
        }
    }

    @Override
    public String toString() {
        return type + ": " + number;
    }
}
