package com.AutoSeller.Project.User.Customer.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.AutoSeller.Project.user.customer.app.Service.CustomerUpdatePasswordService;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdatePasswordDto;

@ExtendWith(MockitoExtension.class)
public class UpdatePasswordServiceTest {

    @Mock
    private CustomerRepositoryPort customerRepositoryPort;
    @Mock
    private PasswordHasher passwordHasher;
    @InjectMocks
    private CustomerUpdatePasswordService updatePasswordService;

    @Test
    @DisplayName("Should update customer password successfully when ID exists")
    void updatePasswordSuccessfully(){

        UUID customerId = UUID.randomUUID();
        Customer existingCustomer = DataExistingCustomerTest.createCustomer(customerId);
        UpdatePasswordDto newPassword = new UpdatePasswordDto( "Autoseller123!", "NewPassword123!");

        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.of(existingCustomer));
        when(passwordHasher.matches(anyString(), anyString())).thenReturn(true);
        when(passwordHasher.encode("NewPassword123!")).thenReturn("hashedValue123");

        updatePasswordService.updatePassword(customerId, newPassword);

        ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
        verify(customerRepositoryPort).saveCustomer(customerCaptor.capture());

        Customer savedCustomer = customerCaptor.getValue();

        assertEquals("hashedValue123", savedCustomer.getPassword().password());
    }
    
    @Test
    @DisplayName("Should throw DataNotFoundException when customer ID does not exist")
    void updatePasswordCustomerNotFound() {
        UUID customerId = UUID.randomUUID();
        UpdatePasswordDto newPassword = new UpdatePasswordDto( "Autoseller123!", "NewPassword123");


        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.empty());

        assertThrows(com.AutoSeller.Project.Exception.DataNotFoundException.class, () -> {
            updatePasswordService.updatePassword(customerId, newPassword);
        });
    }   
}
