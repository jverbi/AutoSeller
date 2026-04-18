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
import com.AutoSeller.Project.user.customer.app.Service.CustomerUpdatePhoneNumberService;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdatePhoneNumberDto;

@ExtendWith(MockitoExtension.class)
public class UpdatePhoneNumberServiceTest {
    
    @Mock
    private CustomerRepositoryPort customerRepositoryPort;
    @Mock
    private PasswordHasher passwordHasher;
    @InjectMocks
    private CustomerUpdatePhoneNumberService updatePhoneNumberService;

    @Test
    @DisplayName("Should update customer phone number successfully when ID exists")
    void updatePhoneNumberSuccessfully() {
        UUID customerId = UUID.randomUUID();
        Customer existingCustomer = DataExistingCustomerTest.createCustomer(customerId);
        UpdatePhoneNumberDto newPhoneNumber = new UpdatePhoneNumberDto("600000001");

        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.of(existingCustomer));
        when(passwordHasher.matches(anyString(), anyString())).thenReturn(true);

        updatePhoneNumberService.updatePhoneNumber(customerId,existingCustomer.getPassword().password(), newPhoneNumber);

        ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
        verify(customerRepositoryPort).saveCustomer(customerCaptor.capture());

        Customer savedCustomer = customerCaptor.getValue();

        assertEquals(newPhoneNumber.phoneNumber(), savedCustomer.getPhoneNumber().number());
    }
    
    @Test
    @DisplayName("Should throw DataNotFoundException when customer ID does not exist")
    void updatePhoneNumberCustomerNotFound() {
        UUID customerId = UUID.randomUUID();
        Customer existingCustomer = DataExistingCustomerTest.createCustomer(customerId);
        UpdatePhoneNumberDto newPhoneNumber = new UpdatePhoneNumberDto("600000001");

        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.empty());

        assertThrows(DataNotFoundException.class, () -> {
            updatePhoneNumberService.updatePhoneNumber(customerId, existingCustomer.getPassword().password(), newPhoneNumber);
        });
    }   
}
