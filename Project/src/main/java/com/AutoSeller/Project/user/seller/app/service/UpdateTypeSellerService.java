package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateTypeSellerInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;

@Service
public class UpdateTypeSellerService implements UpdateTypeSellerInputPort {

    private final SellerRepositoryPort sellerRepositoryPort;
    private final PasswordHasher passwordHasher;
    
    public UpdateTypeSellerService(SellerRepositoryPort sellerRepositoryPort, PasswordHasher passwordHasher) {
        this.sellerRepositoryPort = sellerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void updateTypeSeller(UUID id, String password, TypeSeller typeSeller) {
        // Lógica para atualizar o tipo do vendedor
        Seller seller = sellerRepositoryPort.findById(id)
            .orElseThrow(() -> new DataNotFoundException("Seller not found with id: " + id));

        if(!passwordHasher.matches(password, seller.getPassword().password())) {
            throw new BadCredentialsException("Invalid password");
        }
        seller.updateTypeSeller(typeSeller);
        // Atualizar o tipo do vendedor no banco de dados
        sellerRepositoryPort.saveSeller(seller);
    }
    
}
