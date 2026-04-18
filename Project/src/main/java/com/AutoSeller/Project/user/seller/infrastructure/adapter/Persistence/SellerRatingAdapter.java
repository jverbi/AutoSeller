package com.AutoSeller.Project.user.seller.infrastructure.adapter.Persistence;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.app.inputPort.SellerRatingPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;

@Component
public class SellerRatingAdapter implements SellerRatingPort {

    private final SellerRepositoryPort sellerRepository;

    public SellerRatingAdapter(SellerRepositoryPort sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    @Override
    public void addRatingToSeller(UUID sellerId, int rating) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new DataNotFoundException("Seller not found with id: " + sellerId));
        seller.addRating(rating);
        sellerRepository.saveSeller(seller);
    }
}
