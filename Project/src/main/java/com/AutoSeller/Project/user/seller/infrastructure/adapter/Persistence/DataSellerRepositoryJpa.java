package com.AutoSeller.Project.user.seller.infrastructure.adapter.Persistence;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.AutoSeller.Project.user.seller.infrastructure.Entity.SellerEntity;

@Repository
public interface DataSellerRepositoryJpa extends JpaRepository<SellerEntity, UUID>{
    
    Optional<SellerEntity> findByEmail(String email);
    Optional<SellerEntity> findById(UUID id);

    boolean existsByEmail(String email);
    boolean existsByIdentification(String numberIdentification);
}
