package com.AutoSeller.Project.user.customer.app.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.user.customer.app.inputPort.UpdateAddressInputPort;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.valueObject.Address.Address;

@Service
public class CustomerUpdateAddressService implements UpdateAddressInputPort {

    private final CustomerRepositoryPort customerRepositoryPort;

    public CustomerUpdateAddressService(CustomerRepositoryPort customerRepositoryPort) {
        this.customerRepositoryPort = customerRepositoryPort;
    }

    @Override
    @Transactional
    public void updateAddress(UUID customerId, AddressDto address) {
        
        Customer customer = customerRepositoryPort.findById(customerId)
            .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));
        
        Address newAddress = new Address(
           address.province(),
           address.city(),
           address.zipCode(),
           address.street(),
           address.numberStreet(),
           address.flat(),
           address.door()
        );

        customer.updateAddress(newAddress);
        customerRepositoryPort.saveCustomer(customer);
    }

}
