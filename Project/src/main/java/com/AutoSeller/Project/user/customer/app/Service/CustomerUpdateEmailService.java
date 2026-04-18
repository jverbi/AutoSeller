package com.AutoSeller.Project.user.customer.app.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.app.inputPort.UpdateEmailInputPort;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdateEmailDto;
import com.AutoSeller.Project.user.valueObject.Email;
import com.AutoSeller.Project.user.valueObject.Password;


@Service
public class CustomerUpdateEmailService implements UpdateEmailInputPort {

    private final CustomerRepositoryPort customerRepositoryPort;
    private final PasswordHasher passwordEncoder;

    public CustomerUpdateEmailService(CustomerRepositoryPort customerRepositoryPort, PasswordHasher passwordEncoder) {
        this.customerRepositoryPort = customerRepositoryPort;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void updateEmail(UUID id, UpdateEmailDto emailDto, Password password) {
            //Verifica el formato del email
            Email newEmail = new Email(emailDto.email());

            Customer customer = customerRepositoryPort.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Customer not found with id: " + id));

            if(!passwordEncoder.matches(password.password(), customer.getPassword().password())) {
                throw new BadCredentialsException("Invalid password");
            }

            if(!customer.getEmail().email().equals(newEmail.email()) && customerRepositoryPort.existsByEmail(newEmail.email())) {
                throw new DataNotFoundException("Email " + newEmail + " is already registered");
            }
            customer.updateEmail(newEmail);
            customerRepositoryPort.saveCustomer(customer);
    }


}
