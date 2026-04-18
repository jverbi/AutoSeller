
package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.seller.app.inputPort.DeleteSellerInputport;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.valueObject.Status;

import jakarta.transaction.Transactional;

@Service
public class DeleteSellerService implements DeleteSellerInputport {

    private final SellerRepositoryPort sellerRepositoryPort;
    private final PasswordHasher passwordHasher;

    public DeleteSellerService(SellerRepositoryPort sellerRepositoryPort, PasswordHasher passwordHasher) {
        this.sellerRepositoryPort = sellerRepositoryPort;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void deleteSeller(UUID id, String password) {

        Seller seller = sellerRepositoryPort.findById(id)
            .orElseThrow(() -> new DataNotFoundException("Seller with id " + id + " not found"));

        if (!passwordHasher.matches(password, seller.getPassword().password())) {
            throw new BadCredentialsException("Incorrect password");
        }

        seller.updateStatus(Status.INACTIVE);

        sellerRepositoryPort.saveSeller(seller);
    }
}
