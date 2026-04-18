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

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.app.Service.CustomerUpdateEmailService;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdateEmailDto;

@ExtendWith(MockitoExtension.class)
public class UpdateEmailServiceTest {

    @Mock
    private CustomerRepositoryPort customerRepositoryPort;
    @Mock
    private PasswordHasher passwordHasher;
    @InjectMocks
    private CustomerUpdateEmailService updateEmailService;

    @Test
    @DisplayName("Should update customer email successfully when ID exists")
    void updateEmailSuccessfully(){

        UUID customerId = UUID.randomUUID();
        Customer existingCustomer = DataExistingCustomerTest.createCustomer(customerId);
        UpdateEmailDto newEmail = new UpdateEmailDto("new.email@example.com");
        

        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.of(existingCustomer));
        when(passwordHasher.matches(anyString(), anyString())).thenReturn(true);

        updateEmailService.updateEmail(customerId, newEmail, existingCustomer.getPassword());

        ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
        verify(customerRepositoryPort).saveCustomer(customerCaptor.capture());
        
        Customer savedCustomer = customerCaptor.getValue();

        assertEquals("new.email@example.com",savedCustomer.getEmail().email());
    }
    
    @Test
    @DisplayName("Should throw DataNotFoundException when customer ID does not exist")
    void updateEmailShouldFailWhenCustomerNotFound() {
         
         UUID customerId = UUID.randomUUID();
         UpdateEmailDto newEmail = new UpdateEmailDto("new.email@example.com");
         Customer existingCustomer = DataExistingCustomerTest.createCustomer(customerId);

         when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.empty());

         // Assert that DataNotFoundException is thrown
         assertThrows(DataNotFoundException.class, () -> {
             updateEmailService.updateEmail(customerId, newEmail, existingCustomer.getPassword());
         });
    }
}