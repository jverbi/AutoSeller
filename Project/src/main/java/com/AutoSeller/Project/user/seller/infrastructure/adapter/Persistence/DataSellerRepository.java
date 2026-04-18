package com.AutoSeller.Project.user.seller.infrastructure.adapter.Persistence;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.AutoSeller.Project.Exception.DataExistException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.Exception.SaveDataException;
import com.AutoSeller.Project.user.seller.domain.Seller;
import com.AutoSeller.Project.user.seller.domain.SellerOutPort.SellerRepositoryPort;
import com.AutoSeller.Project.user.seller.infrastructure.Entity.SellerEntity;
import com.AutoSeller.Project.user.seller.infrastructure.adapter.Mappers.SellerMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class DataSellerRepository implements SellerRepositoryPort {

    private final DataSellerRepositoryJpa sellerRepositoryJpa;
    public DataSellerRepository(DataSellerRepositoryJpa sellerRepositoryJpa) {
        this.sellerRepositoryJpa = sellerRepositoryJpa;
    }

    @Override
    public void saveSeller(Seller seller){

        try {
            log.info("Saving seller with email: {}", seller.getEmail().email());
            sellerRepositoryJpa.save(SellerMapper.toEntity(seller));
            log.debug("Seller with email: {} saved successfully", seller.getEmail().email());
        } catch (Exception e) {
            log.error("Error saving seller: {}", e.getMessage());
            throw new SaveDataException("Seller registration in the persistence system could not be completed", e);
        }
    }
    @Override
    public boolean existsByEmail(String email){
        try{
            log.info("Checking if email: {} exists in the database", email);
            boolean exists = sellerRepositoryJpa.existsByEmail(email);
            log.debug("Email: {} exists: {}", email, exists);
            return exists;
        } catch (Exception e) {
            log.error("Error checking if email exists: {}", e.getMessage());
            throw new DataExistException("Error checking if email exists in the persistence system");
        }
    }
    @Override
    public boolean existsByIdentification(String identification){
        try{
            log.info("Checking if identification: {} exists in the database", identification);
            boolean exists = sellerRepositoryJpa.existsByIdentification(identification);
            log.debug("Identification: {} exists: {}", identification, exists);
            return exists;
        } catch (Exception e) {
            log.error("Error checking if identification exists: {}", e.getMessage());
            throw new DataExistException("Error checking if identification exists in the persistence system");
        }
    }
    @Override
    public Optional<Seller> findById(UUID id){
        try {
            log.info("Finding seller by id: {}", id);
            Optional<SellerEntity> sellerEntityOptional = sellerRepositoryJpa.findById(id);
            if (sellerEntityOptional.isPresent()) {
                log.debug("Seller with id: {} found", id);
                return Optional.of(SellerMapper.toDomain(sellerEntityOptional.get()));
            } else {
                log.debug("Seller with id: {} not found", id);
                return Optional.empty();
            }
        } catch (Exception e) {
            log.error("Error finding seller by id: {}", e.getMessage());
            throw new DataNotFoundException("Error finding seller by id in the persistence system");
        }
    }
    @Override
    public Optional<Seller> findByEmail(String email){
        try {
            log.info("Finding seller by email: {}", email);
            Optional<SellerEntity> sellerEntityOptional = sellerRepositoryJpa.findByEmail(email);
            if (sellerEntityOptional.isPresent()) {
                log.debug("Seller with email: {} found", email);
                return Optional.of(SellerMapper.toDomain(sellerEntityOptional.get()));
            } else {
                log.debug("Seller with email: {} not found", email);
                return Optional.empty();
            }
        } catch (Exception e) {
            log.error("Error finding seller by email: {}", e.getMessage());
            throw new DataNotFoundException("Error finding seller by email in the persistence system");
        }
    }
    


}
