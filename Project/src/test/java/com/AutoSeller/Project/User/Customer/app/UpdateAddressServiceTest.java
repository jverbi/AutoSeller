package com.AutoSeller.Project.User.Customer.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

import com.AutoSeller.Project.user.customer.app.Service.CustomerUpdateAddressService;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.valueObject.Address.Province;

@ExtendWith(MockitoExtension.class)
public class UpdateAddressServiceTest {

    @Mock
    private CustomerRepositoryPort customerRepositoryPort;

    @Mock
    private PasswordHasher passwordHasher;
    
    @InjectMocks
    private CustomerUpdateAddressService updateAddressService;


    @Test
    @DisplayName("Should update customer address successfully when ID exists")
    void UpdateAddressSuccessfully(){

        UUID customerId = UUID.randomUUID();
        AddressDto addressDto = DataExistingCustomerTest.createValidAddress();
        Customer existingCustomer = DataExistingCustomerTest.createCustomer(customerId);

        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.of(existingCustomer));
        
        updateAddressService.updateAddress(customerId, addressDto);

        ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
        verify(customerRepositoryPort).saveCustomer(customerCaptor.capture());
        
        Customer savedCustomer = customerCaptor.getValue();

        assertEquals(Province.MADRID, savedCustomer.getAddress().province(), "The province was not updated correctly");
        assertEquals("Madrid", savedCustomer.getAddress().city());
        assertEquals("28001", savedCustomer.getAddress().zipCode());
        assertEquals("Calle Mayor", savedCustomer.getAddress().street());
        assertEquals("10", savedCustomer.getAddress().numberStreet());
        assertEquals(2, savedCustomer.getAddress().flat());
        assertEquals("2", savedCustomer.getAddress().door());
        
    }

    // Test para el caso en que el cliente no existe
    @Test
    @DisplayName("Should throw exception when customer is not found")
    void updateAddressShouldFailWhenCustomerNotFound() {
        
        UUID customerId = UUID.randomUUID();
        AddressDto addressDto = DataExistingCustomerTest.createValidAddress();
        
        // El repositorio devuelve vacío
        when(customerRepositoryPort.findById(customerId)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            updateAddressService.updateAddress(customerId, addressDto);
        });
    }


}
