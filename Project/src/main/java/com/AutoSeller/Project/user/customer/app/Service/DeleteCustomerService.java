package com.AutoSeller.Project.user.customer.app.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.app.inputPort.DeleteCustomerInputport;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.valueObject.Status;

@Service
public class DeleteCustomerService implements DeleteCustomerInputport {

    private final CustomerRepositoryPort customerRepositoryPort;
    private final PasswordHasher passwordHasher;

    public DeleteCustomerService(CustomerRepositoryPort customerRepositoryPort, PasswordHasher passwordHasher) {
        this.customerRepositoryPort = customerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void deleteCustomer(UUID id, String password) {
        
        Customer customer = customerRepositoryPort.findById(id)
            .orElseThrow(() -> new DataNotFoundException("Customer with id " + id + " not found"));

        // Validar la contraseña
        if (!passwordHasher.matches(password, customer.getPassword().password())) {
            throw new BadCredentialsException("Incorrect password");
        }

        customer.updateStatus(Status.INACTIVE);
        customerRepositoryPort.saveCustomer(customer);
    }
    
}
