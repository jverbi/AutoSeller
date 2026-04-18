package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateRatingInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;

@Service
public class UpdateRatingService implements UpdateRatingInputPort {

    private final SellerRepositoryPort sellerRepositoryPort;
    public UpdateRatingService(SellerRepositoryPort sellerRepositoryPort) {
        this.sellerRepositoryPort = sellerRepositoryPort;
    }
    
    @Override
    @Transactional
    public void updateRating( UUID sellerId, int newRating) {
        
        Seller seller = sellerRepositoryPort.findById(sellerId)
                      .orElseThrow(() -> new DataNotFoundException("Seller not found with ID: " + sellerId));
        seller.addRating(newRating);
        
        sellerRepositoryPort.saveSeller(seller);
        
    }
    
}
