package com.AutoSeller.Project.user.customer.app.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.app.inputPort.UpdatePhoneNumberInputPort;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdatePhoneNumberDto;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;

@Service
public class CustomerUpdatePhoneNumberService implements UpdatePhoneNumberInputPort {


    private final CustomerRepositoryPort CustomerRepositoryPort;
    private final PasswordHasher passwordHasher;

    public CustomerUpdatePhoneNumberService(CustomerRepositoryPort CustomerRepositoryPort, PasswordHasher passwordHasher) {
        this.CustomerRepositoryPort = CustomerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void updatePhoneNumber(UUID id, String password, UpdatePhoneNumberDto updatePhoneNumberDto) {
        
        Customer customer = CustomerRepositoryPort.findById(id)
            .orElseThrow(() -> new DataNotFoundException("Customer with email " + id + " not found"));
        
        if(!passwordHasher.matches(password, customer.getPassword().password())) {
            throw new BadCredentialsException("Incorrect password");
        }

        PhoneNumber newPhoneNumber = new PhoneNumber(updatePhoneNumberDto.phoneNumber());
        
        if (customer.getPhoneNumber().equals(newPhoneNumber)) {
            throw new DataNotFoundException("New phone number cannot be the same as the current phone number");
        }

        customer.updatePhoneNumber(newPhoneNumber);
        CustomerRepositoryPort.saveCustomer(customer);
    }
    

}
