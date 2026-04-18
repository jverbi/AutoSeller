package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.BadCredentialsException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.domain.outPort.PasswordHasher;
import com.AutoSeller.Project.user.seller.app.SellerDto.CompanyNameDto;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateCompanyNameInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.CompanyName;

@Service
public class UpdateCompanyNameService implements UpdateCompanyNameInputPort {

    private final SellerRepositoryPort sellerRepository;
    private final PasswordHasher passwordHasher;
    
    public UpdateCompanyNameService(SellerRepositoryPort sellerRepository, PasswordHasher passwordHasher) {
        this.sellerRepository = sellerRepository;
        this.passwordHasher = passwordHasher;
    }

    @Override
    @Transactional
    public void updateCompanyName(UUID sellerId, String password, CompanyNameDto newCompanyName) {
        
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new DataNotFoundException("Seller not found with ID: " + sellerId));

        CompanyName companyName = new CompanyName(
            seller.getTypeSeller(),
            newCompanyName.companyName()
        );
        
        if(!passwordHasher.matches(password, seller.getPassword().password())) {
            throw new BadCredentialsException("Invalid password");
        }
        
        seller.updateCompanyName(companyName);
        sellerRepository.saveSeller(seller);
    }
}
