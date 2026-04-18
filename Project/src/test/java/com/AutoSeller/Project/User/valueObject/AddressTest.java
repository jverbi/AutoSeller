package com.AutoSeller.Project.User.valueObject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.valueObject.Address.Address;
import com.AutoSeller.Project.user.valueObject.Address.Province;

public class AddressTest {
    
    private Province province = Province.ALBACETE;

    @Test
    @DisplayName("Should create a valid Address")
    void shouldCreateValidAddress() {
        Address address = new Address(
            province,
            "Culleredo",
            "15189",
            "Rua Real",
            "12",
            2,
            "B"
        );
    
        assertEquals("Culleredo", address.city());
        assertEquals("15189", address.zipCode());
        assertEquals("Rua Real", address.street());
        assertEquals("12", address.numberStreet());
        assertEquals(2, address.flat());
        assertEquals("B", address.door());
    }

    @Test
    @DisplayName("Should throw when province is null")
    void shouldThrowWhenProvinceIsNull() {
        assertThrows(ValidationObjectException.class, () ->
            new Address(null, "City", "15189", "Street", "10", 1, "A")
        );
    }

    @Test
    @DisplayName("Should throw when city is empty")
    void shouldThrowWhenCityIsEmpty() {
        assertThrows(ValidationObjectException.class, () ->
            new Address(province, "   ", "15189", "Street", "10", 1, "A")
        );
    }

    @Test
    @DisplayName("Should throw when street is empty")
    void shouldThrowWhenStreetIsEmpty() {
        assertThrows(ValidationObjectException.class, () ->
            new Address(province, "City", "15189", "   ", "10", 1, "A")
        );
    }

    @Test
    @DisplayName("Should throw when numberStreet is empty")
    void shouldThrowWhenNumberStreetIsEmpty() {
        assertThrows(ValidationObjectException.class, () ->
            new Address(province, "City", "15189", "Street", "   ", 1, "A")
        );
    }

    @Test
    @DisplayName("Should throw when zipCode is null")
    void shouldThrowWhenZipCodeIsNull() {
        assertThrows(ValidationObjectException.class, () ->
            new Address(province, "City", null, "Street", "10", 1, "A")
        );
    }

    @Test
    @DisplayName("Should throw when zipCode is not 5 digits")
    void shouldThrowWhenZipCodeIsInvalid() {
        assertThrows(ValidationObjectException.class, () ->
            new Address(province, "City", "1234", "Street", "10", 1, "A")
        );

        assertThrows(ValidationObjectException.class, () ->
            new Address(province, "City", "ABCDE", "Street", "10", 1, "A")
        );
    }

    @Test
    @DisplayName("Should throw when flat is negative")
    void shouldThrowWhenFlatIsNegative() {
        assertThrows(ValidationObjectException.class, () ->
            new Address(province, "City", "15189", "Street", "10", -1, "A")
        );
    }

    @Test
    @DisplayName("Should convert null door to empty string")
    void shouldConvertNullDoorToEmptyString() {
        Address address = new Address(
            province,
            "City",
            "15189",
            "Street",
            "10",
            0,
            null
        );

        assertEquals("", address.door());
    }
}
