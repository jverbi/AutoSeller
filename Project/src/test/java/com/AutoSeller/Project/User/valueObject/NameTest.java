package com.AutoSeller.Project.User.valueObject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.valueObject.Name;

public class NameTest {
    
    @Test
    @DisplayName("Should create a valid Name")
    void shouldCreateValidName() {
        Name name = new Name("jUan péRez");

        assertEquals("Juan Pérez", name.name());
    }

    @Test
    @DisplayName("Should throw when name is null")
    void shouldThrowWhenNameIsNull() {
        assertThrows(ValidationObjectException.class, () ->
            new Name(null)
        );
    }

    @Test
    @DisplayName("Should throw when name is blank")
    void shouldThrowWhenNameIsBlank() {
        assertThrows(ValidationObjectException.class, () ->
            new Name("   ")
        );
    }

    @Test
    @DisplayName("Should throw when name is too short")
    void shouldThrowWhenNameIsTooShort() {
        assertThrows(ValidationObjectException.class, () ->
            new Name("A")
        );
    }

    @Test
    @DisplayName("Should throw when name is too long")
    void shouldThrowWhenNameIsTooLong() {
        assertThrows(ValidationObjectException.class, () ->
            new Name("A".repeat(51))
        );
    }

    @Test
    @DisplayName("Should throw when name contains numbers")
    void shouldThrowWhenNameContainsNumbers() {
        assertThrows(ValidationObjectException.class, () ->
            new Name("Juan123")
        );
    }

    @Test
    @DisplayName("Should throw when name contains special characters")
    void shouldThrowWhenNameContainsSpecialCharacters() {
        assertThrows(ValidationObjectException.class, () ->
            new Name("Juan@Perez")
        );
    }

    @Test
    @DisplayName("Should format name correctly")
    void shouldFormatNameCorrectly() {
        Name name = new Name("   mArIa   loPeZ   ");

        assertEquals("Maria Lopez", name.name());
    }
}
