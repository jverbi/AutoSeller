package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataExistException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdatePasswordDto;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateSellerPasswordInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.valueObject.Password;

@Service
public class UpdatePasswordService implements UpdateSellerPasswordInputPort{

    private final SellerRepositoryPort sellerRepositoryPort;
    private final PasswordHasher passwordHasher;

    public UpdatePasswordService(SellerRepositoryPort sellerRepositoryPort, PasswordHasher passwordHasher) {
        this.sellerRepositoryPort = sellerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void updatePassword(UUID id, UpdatePasswordDto password){

        //Buscar el vendedor por su ID
        Seller seller = sellerRepositoryPort.findById(id)
            .orElseThrow(() -> new DataNotFoundException("Seller with email " + id + " not found"));

        //Validar password actual
        if(!passwordHasher.matches(password.oldPassword(), seller.getPassword().password())) {
            throw new BadCredentialsException("Current password is incorrect");
        }

        //Validar nuevo password
        Password newPassword = Password.createValidating(password.newPassword());
        
        if (seller.getPassword().password().equals(newPassword.password())) {
            throw new DataExistException("New password cannot be the same as the current password");
        }

        // Hashear el nuevo password y actualizar el vendedor
        String hashedPassword = passwordHasher.encode(newPassword.password());
        
        Password hashedPasswordValid = new Password(hashedPassword);
        seller.updatePassword(hashedPasswordValid);
        sellerRepositoryPort.saveSeller(seller);




    }
    
}
