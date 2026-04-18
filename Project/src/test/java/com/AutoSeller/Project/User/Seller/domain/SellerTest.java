package com.AutoSeller.Project.User.Seller.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.CompanyName;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TaxId;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;
import com.AutoSeller.Project.user.valueObject.Address.Address;
import com.AutoSeller.Project.user.valueObject.Address.Province;
import com.AutoSeller.Project.user.valueObject.Email;
import com.AutoSeller.Project.user.valueObject.Identification;
import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;
import com.AutoSeller.Project.user.valueObject.LastName;
import com.AutoSeller.Project.user.valueObject.Name;
import com.AutoSeller.Project.user.valueObject.Password;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;
import com.AutoSeller.Project.user.valueObject.Status;

public class SellerTest {

    private Seller createSeller() {
    return new Seller(
        UUID.randomUUID(),
        TypeSeller.PROFESSIONAL,
        new CompanyName(TypeSeller.PROFESSIONAL, "AutoSeller S.L."),
        new TaxId(TypeSeller.PROFESSIONAL, "A28017895", null),
        new Address(
            Province.ASTURIAS,
            "Culleredo",
            "15189",
            "Rua Real",
            "12",
            2,
            "B"
        ),
        new PhoneNumber("612345678"),
        new Email("admin@example.com"),
        new Name("Juan"),
        new LastName("Pérez"),
        new Identification(IdentificationTypeEnum.DNI, "12345678A"),
        Password.createValidating("Abcdef1!"),
        Status.ACTIVE
    );
}
    @Test
    @DisplayName("Should create a seller with ACTIVE status by default")
    void shouldCreateSellerWithActiveStatus() {
        Seller seller = createSeller();

        assertEquals(Status.ACTIVE, seller.getStatus());
    }

    @Test
    @DisplayName("Should update seller admin name")
    void shouldUpdateSellerAdminName() {
        Seller seller = createSeller();
        Name newName = new Name("Carlos");

        seller.updateAdminName(newName);

        assertEquals("Carlos", seller.getAdminName().name());
    }

    @Test
    @DisplayName("Should update seller email")
    void shouldUpdateSellerEmail() {
        Seller seller = createSeller();
        Email newEmail = new Email("carlos@example.com");

        seller.updateEmail(newEmail);

        assertEquals("carlos@example.com", seller.getEmail().email());
    }

    @Test
    @DisplayName("Should update seller status")
    void shouldUpdateSellerStatus() {
        Seller seller = createSeller();

        seller.updateStatus(Status.INACTIVE);

        assertEquals(Status.INACTIVE, seller.getStatus());
    }
}

