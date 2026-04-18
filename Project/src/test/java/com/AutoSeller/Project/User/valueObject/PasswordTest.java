package com.AutoSeller.Project.User.valueObject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.valueObject.Password;

public class PasswordTest {
    
    @Test
    @DisplayName("Should create a valid password using createValidating")
    void shouldCreateValidPassword() {
        Password password = Password.createValidating("Abcdef1!");

        assertEquals("Abcdef1!", password.password());
    }

    @Test
    @DisplayName("Should throw when password is null")
    void shouldThrowWhenPasswordIsNull() {
        assertThrows(ValidationObjectException.class, () ->
            new Password(null)
        );
    }

    @Test
    @DisplayName("Should throw when password is blank")
    void shouldThrowWhenPasswordIsBlank() {
        assertThrows(ValidationObjectException.class, () ->
            new Password("   ")
        );
    }

    @Test
    @DisplayName("Should throw when password is too short")
    void shouldThrowWhenPasswordIsTooShort() {
        assertThrows(ValidationObjectException.class, () ->
            Password.createValidating("Ab1!")
        );
    }

    @Test
    @DisplayName("Should throw when password is too long")
    void shouldThrowWhenPasswordIsTooLong() {
        assertThrows(ValidationObjectException.class, () ->
            Password.createValidating("A".repeat(61))
        );
    }

    @Test
    @DisplayName("Should throw when password lacks uppercase")
    void shouldThrowWhenPasswordLacksUppercase() {
        assertThrows(ValidationObjectException.class, () ->
            Password.createValidating("abcdef1!")
        );
    }

    @Test
    @DisplayName("Should throw when password lacks lowercase")
    void shouldThrowWhenPasswordLacksLowercase() {
        assertThrows(ValidationObjectException.class, () ->
            Password.createValidating("ABCDEF1!")
        );
    }

    @Test
    @DisplayName("Should throw when password lacks digit")
    void shouldThrowWhenPasswordLacksDigit() {
        assertThrows(ValidationObjectException.class, () ->
            Password.createValidating("Abcdefg!")
        );
    }

    @Test
    @DisplayName("Should throw when password lacks special character")
    void shouldThrowWhenPasswordLacksSpecialCharacter() {
        assertThrows(ValidationObjectException.class, () ->
            Password.createValidating("Abcdefg1")
        );
}
}
