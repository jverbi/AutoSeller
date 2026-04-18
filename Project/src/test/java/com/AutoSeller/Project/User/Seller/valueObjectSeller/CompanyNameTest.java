package com.AutoSeller.Project.User.Seller.valueObjectSeller;



import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.CompanyName;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;

class CompanyNameTest {

    @Test
    @DisplayName("INDIVIDUAL sellers should always have companyName = null")
    void individualSellerShouldHaveNullCompanyName() {
        CompanyName companyName = new CompanyName(TypeSeller.INDIVIDUAL, "AutoSeller S.L.");

        assertNull(companyName.name());
    }

    @Test
    @DisplayName("PROFESSIONAL sellers should accept a valid company name")
    void professionalSellerShouldAcceptValidName() {
        CompanyName companyName = new CompanyName(TypeSeller.PROFESSIONAL, "AutoSeller S.L.");

        assertEquals("AutoSeller S.L.", companyName.name());
    }

    @Test
    @DisplayName("PROFESSIONAL sellers should reject null or blank names")
    void professionalSellerShouldRejectNullOrBlank() {
        assertThrows(ValidationObjectException.class,
            () -> new CompanyName(TypeSeller.PROFESSIONAL, null));

        assertThrows(ValidationObjectException.class,
            () -> new CompanyName(TypeSeller.PROFESSIONAL, " "));
    }

    @Test
    @DisplayName("PROFESSIONAL sellers should reject names shorter than 2 characters")
    void professionalSellerShouldRejectTooShortName() {
        assertThrows(ValidationObjectException.class,
            () -> new CompanyName(TypeSeller.PROFESSIONAL, "A"));
    }

    @Test
    @DisplayName("PROFESSIONAL sellers should reject names longer than 100 characters")
    void professionalSellerShouldRejectTooLongName() {
        String longName = "A".repeat(101);

        assertThrows(ValidationObjectException.class,
            () -> new CompanyName(TypeSeller.PROFESSIONAL, longName));
    }

    @Test
    @DisplayName("PROFESSIONAL sellers should reject names with invalid characters")
    void professionalSellerShouldRejectInvalidCharacters() {
        assertThrows(ValidationObjectException.class,
            () -> new CompanyName(TypeSeller.PROFESSIONAL, "AutoSeller@ S.L. "));
    }
}

