package com.AutoSeller.Project.User.valueObject;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.valueObject.Identification;
import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;

class IdentificationTest {

    
    @Test
    @DisplayName("Should create a valid DNI")
    void shouldCreateValidDni() {
        Identification id = new Identification(IdentificationTypeEnum.DNI, "12345678A");

        assertEquals(IdentificationTypeEnum.DNI, id.type());
        assertEquals("12345678A", id.number());
    }

    @Test
    @DisplayName("Should throw when type is null")
    void shouldThrowWhenTypeIsNull() {
        assertThrows(ValidationObjectException.class, () ->
            new Identification(null, "12345678A")
        );
    }

    @Test
    @DisplayName("Should throw when number is null")
    void shouldThrowWhenNumberIsNull() {
        assertThrows(ValidationObjectException.class, () ->
            new Identification(IdentificationTypeEnum.DNI, null)
        );
    }

    @Test
    @DisplayName("Should throw when number is blank")
    void shouldThrowWhenNumberIsBlank() {
        assertThrows(ValidationObjectException.class, () ->
            new Identification(IdentificationTypeEnum.DNI, "   ")
        );
    }

    @Test
    @DisplayName("Should throw when DNI format is invalid")
    void shouldThrowWhenDniFormatIsInvalid() {
        assertThrows(ValidationObjectException.class, () ->
            new Identification(IdentificationTypeEnum.DNI, "123456789")
        );
    }

    @Test
    @DisplayName("Should throw when PASSPORT format is invalid")
    void shouldThrowWhenPassportFormatIsInvalid() {
        assertThrows(ValidationObjectException.class, () ->
            new Identification(IdentificationTypeEnum.PASSPORT, "12345678A")
        );
    }

    @Test
    @DisplayName("Should throw when NIE format is invalid")
    void shouldThrowWhenNieFormatIsInvalid() {
        assertThrows(ValidationObjectException.class, () ->
            new Identification(IdentificationTypeEnum.NIE, "12345678A")
        );
    }

    @Test
    @DisplayName("Should normalize number to uppercase and trim")
    void shouldNormalizeNumber() {
        Identification id = new Identification(IdentificationTypeEnum.DNI, "   12345678a   ");

        assertEquals("12345678A", id.number());
    }
}