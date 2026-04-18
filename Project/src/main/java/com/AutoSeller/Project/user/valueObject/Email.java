package com.AutoSeller.Project.user.valueObject;

import java.util.regex.Pattern;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Email(String email) {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public Email {

        if (email == null || email.isBlank()){
            throw new ValidationObjectException("Email cannot be null or blank");
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new ValidationObjectException("Invalid email format "+ email + " is not a valid email address");
        }

        email = email.toLowerCase().trim();
    }


}
