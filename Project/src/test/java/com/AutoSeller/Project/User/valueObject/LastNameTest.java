package com.AutoSeller.Project.User.valueObject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.valueObject.LastName;

public class LastNameTest {
    
    @Test
    @DisplayName("Should create a valid LastName")
    void shouldCreateValidLastName() {
        LastName lastName = new LastName("gArCiA loPeZ");

        assertEquals("Garcia Lopez", lastName.lastName());
    }

    @Test
    @DisplayName("Should throw when last name is null")
    void shouldThrowWhenLastNameIsNull() {
        assertThrows(ValidationObjectException.class, () ->
            new LastName(null)
        );
    }

    @Test
    @DisplayName("Should throw when last name is blank")
    void shouldThrowWhenLastNameIsBlank() {
        assertThrows(ValidationObjectException.class, () ->
            new LastName("   ")
        );
    }

    @Test
    @DisplayName("Should throw when last name is too short")
    void shouldThrowWhenLastNameIsTooShort() {
        assertThrows(ValidationObjectException.class, () ->
            new LastName("A")
        );
    }

    @Test
    @DisplayName("Should throw when last name is too long")
    void shouldThrowWhenLastNameIsTooLong() {
        assertThrows(ValidationObjectException.class, () ->
            new LastName("A".repeat(51))
        );
    }

    @Test
    @DisplayName("Should throw when last name contains numbers")
    void shouldThrowWhenLastNameContainsNumbers() {
        assertThrows(ValidationObjectException.class, () ->
            new LastName("Garcia123")
        );
    }

    @Test
    @DisplayName("Should throw when last name contains special characters")
    void shouldThrowWhenLastNameContainsSpecialCharacters() {
        assertThrows(ValidationObjectException.class, () ->
            new LastName("Garcia@Lopez")
        );
    }

    @Test
    @DisplayName("Should format last name correctly")
    void shouldFormatLastNameCorrectly() {
        LastName lastName = new LastName("   mArTiNeZ   roDrIgUeZ   ");

        assertEquals("Martinez Rodriguez", lastName.lastName());
    }
}
