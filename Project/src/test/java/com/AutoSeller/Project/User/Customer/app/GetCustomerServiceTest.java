package com.AutoSeller.Project.User.Customer.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.app.Service.GetCustomerService;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;

@ExtendWith(MockitoExtension.class)
public class GetCustomerServiceTest {

    @Mock
    private CustomerRepositoryPort customerRepositoryPort;

    @InjectMocks
    private GetCustomerService getCustomerService;

    @Test
    @DisplayName("Should return customer data successfully when ID exists")
    void getCustomerDataSuccessfully() {

        UUID customerId = UUID.randomUUID();

        Customer mockCustomer = mock(Customer.class);
        
        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.of(mockCustomer));

        Customer result = getCustomerService.getCustomerData(customerId);

        assertNotNull(result, "El cliente devuelto no debería ser nulo");

        verify(customerRepositoryPort, times(1)).findById(customerId);

        assertEquals(mockCustomer, result);

    }

    @Test
    @DisplayName("Should throw DataNotFoundException when customer ID does not exist")
    void shouldThrowExceptionWhenCustomerNotFound() {
    
       UUID customerId = UUID.randomUUID();
       when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.empty());

    
        assertThrows(DataNotFoundException.class, () -> {
           getCustomerService.getCustomerData(customerId);
        });
    }
    
}
