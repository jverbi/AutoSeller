package com.AutoSeller.Project.user.customer.app.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataExistException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.app.inputPort.UpdatePasswordInputPort;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdatePasswordDto;
import com.AutoSeller.Project.user.valueObject.Password;

@Service
public class CustomerUpdatePasswordService implements UpdatePasswordInputPort{

    private final CustomerRepositoryPort customerRepositoryPort;
    private final PasswordHasher passwordHasher;

    public CustomerUpdatePasswordService(CustomerRepositoryPort customerRepositoryPort, PasswordHasher passwordHasher) {
        this.customerRepositoryPort = customerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void updatePassword(UUID id, UpdatePasswordDto password){

        //Buscar el cliente por su ID
        Customer customer = customerRepositoryPort.findById(id)
            .orElseThrow(() -> new DataNotFoundException("Customer with email " + id + " not found"));

        //Validar password actual
        if(!passwordHasher.matches(password.oldPassword(), customer.getPassword().password())) {
            throw new BadCredentialsException("Current password is incorrect");
        }

        //Validar nuevo password
        Password newPassword = Password.createValidating(password.newPassword());
        
        if (customer.getPassword().password().equals(newPassword.password())) {
            throw new DataExistException("New password cannot be the same as the current password");
        }

        // Hashear el nuevo password y actualizar el cliente
        String hashedPassword = passwordHasher.encode(newPassword.password());
        
        Password hashedPasswordValid = new Password(hashedPassword);
        customer.updatePassword(hashedPasswordValid);
        customerRepositoryPort.saveCustomer(customer);




    }
    
}
