package com.AutoSeller.Project.User.valueObject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.valueObject.Email;

public class EmailTest {
    
    @Test
    @DisplayName("Should create a valid Email")
    void shouldCreateValidEmail() {
        Email email = new Email("test@example.com");

        assertEquals("test@example.com", email.email());
    }

    @Test
    @DisplayName("Should throw when email is null")
    void shouldThrowWhenEmailIsNull() {
        assertThrows(ValidationObjectException.class, () ->
            new Email(null)
        );
    }

    @Test
    @DisplayName("Should throw when email is blank")
    void shouldThrowWhenEmailIsBlank() {
        assertThrows(ValidationObjectException.class, () ->
            new Email("")
        );
    }

    @Test
    @DisplayName("Should throw when email has invalid format")
    void shouldThrowWhenEmailHasInvalidFormat() {
        assertThrows(ValidationObjectException.class, () -> new Email("invalid-email"));
        assertThrows(ValidationObjectException.class, () -> new Email("missing@domain"));
        assertThrows(ValidationObjectException.class, () -> new Email("@missinglocal.com"));
    }


}
