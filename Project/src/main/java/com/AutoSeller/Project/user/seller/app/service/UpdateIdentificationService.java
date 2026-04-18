package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataExistException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateSellerIdentificationInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.valueObject.Identification;

@Service
public class UpdateIdentificationService implements UpdateSellerIdentificationInputPort {

    private final SellerRepositoryPort sellerRepositoryPort;
    private final PasswordHasher passwordHasher;

    public UpdateIdentificationService(SellerRepositoryPort sellerRepositoryPort, PasswordHasher passwordHasher) {
        this.sellerRepositoryPort = sellerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void updateIdentification(UUID id, String password, IdentificationDto identification) {
        
        Identification newIdentification = new Identification(
            identification.type(),
            identification.number()
        );

        Seller seller = sellerRepositoryPort.findById(id)
            .orElseThrow(() -> new DataNotFoundException("Seller not found with id: " + id));

        if(!passwordHasher.matches(password, seller.getPassword().password())) {
            throw new BadCredentialsException("Invalid password");
        }

        if(!seller.getAdminIdentification().number().equals(newIdentification.number()) && sellerRepositoryPort.existsByIdentification(newIdentification.number())) {
            throw new DataExistException("Identification " + newIdentification.number() + " is already registered");
        }
        seller.updateAdminIdentification(newIdentification);
        sellerRepositoryPort.saveSeller(seller);
    }

}
