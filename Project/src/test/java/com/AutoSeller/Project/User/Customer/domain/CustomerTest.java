package com.AutoSeller.Project.User.Customer.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.valueObject.Email;
import com.AutoSeller.Project.user.valueObject.Identification;
import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;
import com.AutoSeller.Project.user.valueObject.LastName;
import com.AutoSeller.Project.user.valueObject.Name;
import com.AutoSeller.Project.user.valueObject.Password;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;
import com.AutoSeller.Project.user.valueObject.Status;
import com.AutoSeller.Project.user.valueObject.Address.Address;
import com.AutoSeller.Project.user.valueObject.Address.Province;

public class CustomerTest {
    
    private Customer createCustomer() {
        return new Customer(
            UUID.randomUUID(),
            new Identification(IdentificationTypeEnum.DNI, "12345678A"),
            new Name("Juan"),
            new LastName("Pérez"),
            new Email("juan@example.com"),
            new PhoneNumber("612345678"),
            new Address(
                Province.ASTURIAS,
                "Culleredo",
                "15189",
                "Rua Real",
                "12",
                2,
                "B"
            ),
            Password.createValidating("Abcdef1!"),
            Status.ACTIVE
        );
    }

    @Test
    @DisplayName("Should create a customer with ACTIVE status by default")
    void shouldCreateCustomerWithActiveStatus() {
        Customer customer = createCustomer();

        assertEquals(Status.ACTIVE, customer.getStatus());
    }

    @Test
    @DisplayName("Should update customer name")
    void shouldUpdateCustomerName() {
        Customer customer = createCustomer();
        Name newName = new Name("Carlos");

        customer.updateName(newName);

        assertEquals("Carlos", customer.getName().name());
    }

    @Test
    @DisplayName("Should update customer email")
    void shouldUpdateCustomerEmail() {
        Customer customer = createCustomer();
        Email newEmail = new Email("carlos@example.com");

        customer.updateEmail(newEmail);

        assertEquals("carlos@example.com", customer.getEmail().email());
    }

    @Test
    @DisplayName("Should update customer status")
    void shouldUpdateCustomerStatus() {
        Customer customer = createCustomer();

        customer.updateStatus(Status.INACTIVE);

        assertEquals(Status.INACTIVE, customer.getStatus());
    }
}
