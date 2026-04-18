package com.AutoSeller.Project.user.valueObject;

import java.util.regex.Pattern;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Password(String password) {

    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");
    
    public Password {
        if (password == null || password.isBlank()) {
            throw new ValidationObjectException("Password cannot be null or blank");
        }
    }
    public static Password createValidating(String plainPassword) {
        if (plainPassword.length() < 8 || plainPassword.length() > 60) {
            throw new ValidationObjectException("Password must be between 8 and 60 characters long");
        }
        if (!PASSWORD_PATTERN.matcher(plainPassword).matches()) {
            throw new ValidationObjectException("Password must include uppercase, lowercase, digit and special character");
        }
        return new Password(plainPassword);
    }

    public static Password fromHash(String hash) {
        return new Password(hash); 
    }
}
