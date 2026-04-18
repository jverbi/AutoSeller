package com.AutoSeller.Project.user.seller.domain.SellerOutPort;

import java.util.Optional;
import java.util.UUID;

import com.AutoSeller.Project.user.seller.domain.Seller;

public interface SellerRepositoryPort {
    
    void saveSeller(Seller seller);
    Optional<Seller> findById(UUID sellerId);
    Optional<Seller> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByIdentification(String identificationNumber);

}
