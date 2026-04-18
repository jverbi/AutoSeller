package com.AutoSeller.Project.user.valueObject.Address;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public class ValueObjectValidation {

    public static void validateNotNull(Object value, String message) {
        if (value == null) {
            throw new ValidationObjectException(message);
        }
    }

    public static void validateNotEmpty(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationObjectException(message);
        }
    }

    public static void validatePositive(int value, String message) {
        if (value < 0) { // O <= 0 según tu regla
            throw new ValidationObjectException(message);
        }
    }
}
