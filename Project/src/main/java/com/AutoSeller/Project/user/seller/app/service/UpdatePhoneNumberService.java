package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdatePhoneNumberDto;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateSellerPhoneNumberInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;

@Service
public class UpdatePhoneNumberService implements UpdateSellerPhoneNumberInputPort {


    private final SellerRepositoryPort sellerRepositoryPort;
    private final PasswordHasher passwordHasher;

    public UpdatePhoneNumberService(SellerRepositoryPort sellerRepositoryPort, PasswordHasher passwordHasher) {
        this.sellerRepositoryPort = sellerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void updatePhoneNumber(UUID id, String password, UpdatePhoneNumberDto updatePhoneNumberDto) {
        
        Seller seller = sellerRepositoryPort.findById(id)
            .orElseThrow(() -> new DataNotFoundException("Seller with email " + id + " not found"));
        
        if(!passwordHasher.matches(password, seller.getPassword().password())) {
            throw new BadCredentialsException("Incorrect password");
        }

        PhoneNumber newPhoneNumber = new PhoneNumber(updatePhoneNumberDto.phoneNumber());
        
        if (seller.getPhoneNumber().equals(newPhoneNumber)) {
            throw new DataNotFoundException("New phone number cannot be the same as the current phone number");
        }

        seller.updatePhoneNumber(newPhoneNumber);
        sellerRepositoryPort.saveSeller(seller);
    }
    

}
