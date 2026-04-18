package com.AutoSeller.Project.user.valueObject;

import java.util.regex.Pattern;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record PhoneNumber(String number) {

    private static final Pattern PHONE_NUMBER_PATTERN = Pattern.compile("^[6,7,8,9][0-9]{8}$");
    
    public PhoneNumber{


        if(number == null || number.isBlank()){
            throw new ValidationObjectException("Phone number cannot be null or blank");
        }

        if(!PHONE_NUMBER_PATTERN.matcher(number).matches()){
            throw new ValidationObjectException("Phone number is not valid");
        }
    }
    
}
