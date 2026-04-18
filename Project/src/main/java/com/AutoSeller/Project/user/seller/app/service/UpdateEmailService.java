package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.dtoCommon.UpdateEmailDto;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateSellerEmailInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.valueObject.Email;


@Service
public class UpdateEmailService implements UpdateSellerEmailInputPort {

    private final SellerRepositoryPort sellerRepositoryPort;
    private final PasswordHasher passwordEncoder;

    public UpdateEmailService(SellerRepositoryPort sellerRepositoryPort, PasswordHasher passwordEncoder) {
        this.sellerRepositoryPort = sellerRepositoryPort;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void updateEmail(UUID id, UpdateEmailDto emailDto, String password) {
            //Verifica el formato del email
            Email newEmail = new Email(emailDto.email());

            Seller seller = sellerRepositoryPort.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Seller not found with id: " + id));

            if(!passwordEncoder.matches(password, seller.getPassword().password())) {
                throw new BadCredentialsException("Invalid password");
            }

            if(!seller.getEmail().email().equals(newEmail.email()) && sellerRepositoryPort.existsByEmail(newEmail.email())) {
                throw new DataNotFoundException("Email " + newEmail + " is already registered");
            }
            seller.updateEmail(newEmail);
            sellerRepositoryPort.saveSeller(seller);
    }


}
