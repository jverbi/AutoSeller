package com.AutoSeller.Project.user.customer.infrastructure.adapter.Persistence;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AutoSeller.Project.user.customer.infrastructure.entity.CustomerEntity;

@Repository
public interface DataCustomerRepositoryJpa extends JpaRepository<CustomerEntity, UUID>{
    
    Optional<CustomerEntity> findByEmail(String email);
    Optional<CustomerEntity> findById(UUID id);

    boolean existsByEmail(String email);
    boolean existsByIdentification(String numberIdentification);
}
