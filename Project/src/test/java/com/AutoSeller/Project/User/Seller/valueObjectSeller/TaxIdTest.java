package com.AutoSeller.Project.User.Seller.valueObjectSeller;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TaxId;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;


class TaxIdTest {

    

    @Test
    @DisplayName("INDIVIDUAL sellers should always have taxId = null and typeCompany = null")
    void individualSellerShouldHaveNullTaxId() {
        TaxId taxId = new TaxId(TypeSeller.INDIVIDUAL, "B12345678", "Sociedad Limitada");

        assertNull(taxId.taxId());
        assertNull(taxId.typeCompany());
    }

    

    @Test
    @DisplayName("PROFESSIONAL sellers should accept a valid CIF with correct control digit")
    void professionalSellerShouldAcceptValidCIF() {
        TaxId taxId = new TaxId(TypeSeller.PROFESSIONAL, "A58818501", null);

        assertEquals("A58818501", taxId.taxId());
        assertEquals("Sociedad Anónima", taxId.typeCompany());
    }



    @Test
    @DisplayName("PROFESSIONAL sellers should reject null or blank CIF")
    void professionalSellerShouldRejectNullOrBlank() {
        assertThrows(ValidationObjectException.class,
            () -> new TaxId(TypeSeller.PROFESSIONAL, null, null));

        assertThrows(ValidationObjectException.class,
            () -> new TaxId(TypeSeller.PROFESSIONAL, " ", null));
    }

    @Test
    @DisplayName("PROFESSIONAL sellers should reject CIF with invalid format")
    void professionalSellerShouldRejectInvalidFormat() {
        assertThrows(ValidationObjectException.class,
            () -> new TaxId(TypeSeller.PROFESSIONAL, "12345678A", null)); // No empieza por letra válida

        assertThrows(ValidationObjectException.class,
            () -> new TaxId(TypeSeller.PROFESSIONAL, "B1234A", null)); // Demasiado corto

        assertThrows(ValidationObjectException.class,
            () -> new TaxId(TypeSeller.PROFESSIONAL, "B1234567890", null)); // Demasiado largo

        assertThrows(ValidationObjectException.class,
            () -> new TaxId(TypeSeller.PROFESSIONAL, "B1234567Z", null)); // Control inválido
    }


    @Test
    @DisplayName("PROFESSIONAL sellers should reject CIF with incorrect control digit")
    void professionalSellerShouldRejectInvalidControlDigit() {
        // CIF válido sería B25109220, pero cambiamos el último dígito
        assertThrows(ValidationObjectException.class,
            () -> new TaxId(TypeSeller.PROFESSIONAL, "B25109221", null));
    }

    

    @Test
    @DisplayName("PROFESSIONAL sellers should map company type correctly based on CIF letter")
    void professionalSellerShouldMapCompanyTypeCorrectly() {
        TaxId taxId = new TaxId(TypeSeller.PROFESSIONAL, "A58818501", null); 

        assertEquals("Sociedad Anónima", taxId.typeCompany());
    }
}

