package com.AutoSeller.Project.User.valueObject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;

public class PhoneNumberTest {
    
    @Test
    @DisplayName("Should create a valid phone number")
    void shouldCreateValidPhoneNumber() {
        PhoneNumber number = new PhoneNumber("612345678");

        assertEquals("612345678", number.number());
    }

    @Test
    @DisplayName("Should throw when phone number is null")
    void shouldThrowWhenPhoneNumberIsNull() {
        assertThrows(ValidationObjectException.class, () ->
            new PhoneNumber(null)
        );
    }

    @Test
    @DisplayName("Should throw when phone number is blank")
    void shouldThrowWhenPhoneNumberIsBlank() {
        assertThrows(ValidationObjectException.class, () ->
            new PhoneNumber("   ")
        );
    }

    @Test
    @DisplayName("Should throw when phone number has invalid format")
    void shouldThrowWhenPhoneNumberIsInvalid() {
        assertThrows(ValidationObjectException.class, () ->
            new PhoneNumber("512345678") // empieza por 5
        );

        assertThrows(ValidationObjectException.class, () ->
            new PhoneNumber("61234567") // 8 dígitos
        );

        assertThrows(ValidationObjectException.class, () ->
            new PhoneNumber("6123456789") // 10 dígitos
        );

        assertThrows(ValidationObjectException.class, () ->
            new PhoneNumber("6A2345678") // letra
        );
    }
}
