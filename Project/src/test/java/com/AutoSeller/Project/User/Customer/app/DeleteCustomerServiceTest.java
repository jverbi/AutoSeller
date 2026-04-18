package com.AutoSeller.Project.User.Customer.app;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.app.Service.DeleteCustomerService;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.valueObject.Email;
import com.AutoSeller.Project.user.valueObject.Identification;
import com.AutoSeller.Project.user.valueObject.LastName;
import com.AutoSeller.Project.user.valueObject.Name;
import com.AutoSeller.Project.user.valueObject.Password;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;
import com.AutoSeller.Project.user.valueObject.Status;
import com.AutoSeller.Project.user.valueObject.Address.Address;

@ExtendWith(MockitoExtension.class)
public class DeleteCustomerServiceTest {

    @Mock
    private CustomerRepositoryPort customerRepositoryPort;

    @Mock
    private PasswordHasher passwordHasher;

    @InjectMocks
    private DeleteCustomerService deleteCustomerService;

    @Test
    void deleteCustomerLogicallySuccessfully() {

        UUID customerId = UUID.randomUUID();
        String rawPassword = "SafePass123!";
        
        Customer existingCustomer = new Customer(
            customerId, 
            mock(Identification.class), 
            mock(Name.class), 
            mock(LastName.class), 
            mock(Email.class), 
            mock(PhoneNumber.class), 
            mock(Address.class), 
            Password.fromHash("$2a$12$hash_en_bd"), 
            Status.ACTIVE // Estado inicial del cliente
        );

        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.of(existingCustomer));
        when(passwordHasher.matches(eq(rawPassword), anyString())).thenReturn(true);


        deleteCustomerService.deleteCustomer(customerId, rawPassword);

        verify(customerRepositoryPort).saveCustomer(argThat(customer -> 
            customer.getStatus() == Status.INACTIVE && 
            customer.getCustomerId().equals(customerId)
        ));
    }
    @Test
    void shouldThrowExceptionWhenPasswordIsIncorrect() {

        UUID customerId = UUID.randomUUID();
        String wrongPassword = "wrongPassword";
        Customer mockCustomer = createActiveCustomer(customerId);

        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.of(mockCustomer));
        when(passwordHasher.matches(anyString(), anyString())).thenReturn(false);


        assertThrows(BadCredentialsException.class, () -> {
        deleteCustomerService.deleteCustomer(customerId, wrongPassword);
        });

        verify(customerRepositoryPort, never()).saveCustomer(any());
    }
    void shouldThrowExceptionWhenCustomerNotFound() {

        UUID nonExistentId = UUID.randomUUID();
        when(customerRepositoryPort.findById(nonExistentId)).thenReturn(Optional.empty());

    
        assertThrows(DataNotFoundException.class, () -> {
            deleteCustomerService.deleteCustomer(nonExistentId, "anyPassword");
        });
    }

    private Customer createActiveCustomer(UUID customerId) {
        return new Customer(
            customerId, 
            mock(Identification.class), 
            new Name("Juan"),      // <-- Usa el Value Object si es necesario
            new LastName("Perez"), // <-- Usa el Value Object si es necesario
            mock(Email.class), 
            mock(PhoneNumber.class), 
            mock(Address.class), 
            Password.fromHash("hash"), 
            Status.ACTIVE
        );
    }
    
    
}
