package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.seller.app.inputPort.GetSellerInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;

@Service
public class GetSellerService implements GetSellerInputPort{

    private final SellerRepositoryPort sellerRepository;

    public GetSellerService(SellerRepositoryPort sellerRepository){
        this.sellerRepository = sellerRepository;
    }

    @Override
    public Seller getSellerData(UUID sellerId){
        return sellerRepository.findById(sellerId)
               .orElseThrow(() -> new DataNotFoundException("Seller not found with ID: " + sellerId));

    }
    
}
