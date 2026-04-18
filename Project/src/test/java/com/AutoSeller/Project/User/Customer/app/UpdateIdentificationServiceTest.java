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

import com.AutoSeller.Project.user.customer.app.Service.CustomerUpdateIdentificationService;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;
import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;

@ExtendWith(MockitoExtension.class)
public class UpdateIdentificationServiceTest {

    @InjectMocks
    private CustomerUpdateIdentificationService updateIdentificationService;
    @Mock
    private CustomerRepositoryPort customerRepositoryPort;
    @Mock
    private PasswordHasher passwordHasher;

    @Test
    @DisplayName("Should update customer identification successfully when ID exists")
    void UpdateIdentificationSuccessfully(){

        UUID customerId = UUID.randomUUID();
        Customer existingCustomer = DataExistingCustomerTest.createCustomer(customerId);
        IdentificationDto identification = new IdentificationDto(IdentificationTypeEnum.NIE, "X2345678Z");

        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.of(existingCustomer));
        when(passwordHasher.matches(anyString(), anyString())).thenReturn(true);

        updateIdentificationService.updateIdentification(customerId, existingCustomer.getPassword().password(), identification);

        ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
        verify(customerRepositoryPort).saveCustomer(customerCaptor.capture());

        Customer savedCustomer = customerCaptor.getValue();

        assertEquals(IdentificationTypeEnum.NIE, savedCustomer.getIdentification().type());
        assertEquals("X2345678Z", savedCustomer.getIdentification().number());
    }

    @Test
    @DisplayName("Should throw DataNotFoundException when customer ID does not exist")
    void updateIdentificationCustomerNotFound() {
        UUID customerId = UUID.randomUUID();
        IdentificationDto identification = new IdentificationDto(IdentificationTypeEnum.NIE, "X2345678Z");

        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.empty());

        assertThrows(com.AutoSeller.Project.Exception.DataNotFoundException.class, () -> {
            updateIdentificationService.updateIdentification(customerId, "anyPassword", identification);
        });
    }   
    

}
