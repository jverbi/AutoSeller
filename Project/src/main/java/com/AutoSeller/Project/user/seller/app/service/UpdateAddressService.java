package com.AutoSeller.Project.user.seller.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.seller.app.inputPort.UpdateSellerAddressInputPort;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.valueObject.Address.Address;

@Service
public class UpdateAddressService implements UpdateSellerAddressInputPort {

    private final SellerRepositoryPort sellerRepositoryPort;

    public UpdateAddressService(SellerRepositoryPort sellerRepositoryPort) {
        this.sellerRepositoryPort = sellerRepositoryPort;
    }

    @Override
    @Transactional
    public void updateAddress(UUID sellerId, AddressDto address) {
        
        Seller seller = sellerRepositoryPort.findById(sellerId)
            .orElseThrow(() -> new DataNotFoundException("Seller not found with id: " + sellerId));
        
        Address newAddress = new Address(
           address.province(),
           address.city(),
           address.zipCode(),
           address.street(),
           address.numberStreet(),
           address.flat(),
           address.door()
        );

        seller.updateAddress(newAddress);
        sellerRepositoryPort.saveSeller(seller);
    }

}
