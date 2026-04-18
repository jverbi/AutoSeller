package com.AutoSeller.Project.user.customer.app.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.AutoSeller.Project.Exception.DataExistException;
import com.AutoSeller.Project.user.customer.app.dtoCustomer.RegisterCustomerDto;
import com.AutoSeller.Project.user.customer.app.inputPort.RegisterCustomerInputPort;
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


import jakarta.transaction.Transactional;

@Service
public class RegisterCustomerService implements RegisterCustomerInputPort {

    private final CustomerRepositoryPort customerRepositoryPort;
    private final PasswordHasher passwordHasher;

    public RegisterCustomerService(CustomerRepositoryPort customerRepositoryPort, PasswordHasher passwordHasher) {
        this.customerRepositoryPort = customerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void registerCustomer(RegisterCustomerDto registerCustomer) {
        //Verifica el formato del email
        Email email = new Email(registerCustomer.email());

        //Identificar si ya esta registrado el cliente por email
        if (customerRepositoryPort.existsByEmail(email.email())) {
            throw new DataExistException("Email " + email + " is already registered");
        }
        
        UUID id = UUID.randomUUID(); // Genera un ID único para el cliente
        Name name = new Name(registerCustomer.name());
        LastName lastName = new LastName(registerCustomer.lastName());
        PhoneNumber phone = new PhoneNumber(registerCustomer.phoneNumber());

        Address address = new Address(
            registerCustomer.address().province(),
            registerCustomer.address().city(),
            registerCustomer.address().zipCode(),
            registerCustomer.address().street(),
            registerCustomer.address().numberStreet(),
            registerCustomer.address().flat(),
            registerCustomer.address().door()
        );

        Password password = Password.createValidating(registerCustomer.password());
        Identification identification = new Identification(
            registerCustomer.identification().type(),
            registerCustomer.identification().number()
        );

        //hashear la contraseña
        String hashedPassword = passwordHasher.encode(password.password());
        Password hashedPasswordValid = Password.fromHash(hashedPassword);


        Status status = Status.ACTIVE;

        Customer customer = new Customer(
            id, 
            identification,
            name,
            lastName,
            email,
            phone,
            address,
            hashedPasswordValid,
            status
        );
        customerRepositoryPort.saveCustomer(customer);
    }

}
