package com.AutoSeller.Project.user.customer.app.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataExistException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.app.inputPort.UpdateIdentificationInputPort;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;
import com.AutoSeller.Project.user.valueObject.Identification;

@Service
public class CustomerUpdateIdentificationService implements UpdateIdentificationInputPort {

    private final CustomerRepositoryPort customerRepositoryPort;
    private final PasswordHasher passwordHasher;

    public CustomerUpdateIdentificationService(CustomerRepositoryPort customerRepositoryPort, PasswordHasher passwordHasher) {
        this.customerRepositoryPort = customerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void updateIdentification(UUID id, String password, IdentificationDto identification) {
        
        Identification newIdentification = new Identification(
            identification.type(),
            identification.number()
        );

        Customer customer = customerRepositoryPort.findById(id)
            .orElseThrow(() -> new DataNotFoundException("Customer not found with id: " + id));

        if(!passwordHasher.matches(password, customer.getPassword().password())) {
            throw new BadCredentialsException("Invalid password");
        }
        
        if(!customer.getIdentification().number().equals(newIdentification.number()) && customerRepositoryPort.existsByIdentification(newIdentification.number())) {
            throw new DataExistException("Identification " + newIdentification.number() + " is already registered");
        }
        customer.updateIdentification(newIdentification);
        customerRepositoryPort.saveCustomer(customer);
    }

}
