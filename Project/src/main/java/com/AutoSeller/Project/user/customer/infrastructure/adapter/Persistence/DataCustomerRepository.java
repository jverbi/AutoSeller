package com.AutoSeller.Project.user.customer.infrastructure.adapter.Persistence;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.AutoSeller.Project.Exception.DataExistException;
import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.Exception.SaveDataException;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;
import com.AutoSeller.Project.user.customer.infrastructure.adapter.Mappers.CustomerMapper;
import com.AutoSeller.Project.user.customer.infrastructure.entity.CustomerEntity;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class DataCustomerRepository implements CustomerRepositoryPort {

    private final DataCustomerRepositoryJpa dataCustomerRepositoryJpa;
    public DataCustomerRepository(DataCustomerRepositoryJpa dataCustomerRepositoryJpa) {
        this.dataCustomerRepositoryJpa = dataCustomerRepositoryJpa;
    }

    @Override
    public void saveCustomer(Customer customer){

        try {
            log.info("Saving customer with email: {}", customer.getEmail().email());
            dataCustomerRepositoryJpa.save(CustomerMapper.toEntity(customer));
            log.debug("Customer with email: {} saved successfully", customer.getEmail().email());
        } catch (Exception e) {
            log.error("Error saving customer: {}", e.getMessage());
            throw new SaveDataException("Customer registration in the persistence system could not be completed", e);
        }
    }
    @Override
    public boolean existsByEmail(String email){
        try{
            log.info("Checking if email: {} exists in the database", email);
            boolean exists = dataCustomerRepositoryJpa.existsByEmail(email);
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
            boolean exists = dataCustomerRepositoryJpa.existsByIdentification(identification);
            log.debug("Identification: {} exists: {}", identification, exists);
            return exists;
        } catch (Exception e) {
            log.error("Error checking if identification exists: {}", e.getMessage());
            throw new DataExistException("Error checking if identification exists in the persistence system");
        }
    }
    @Override
    public Optional<Customer> findById(UUID id){
        try {
            log.info("Finding customer by id: {}", id);
            Optional<CustomerEntity> customerEntityOptional = dataCustomerRepositoryJpa.findById(id);
            if (customerEntityOptional.isPresent()) {
                log.debug("Customer with id: {} found", id);
                return Optional.of(CustomerMapper.toDomain(customerEntityOptional.get()));
            } else {
                log.debug("Customer with id: {} not found", id);
                return Optional.empty();
            }
        } catch (Exception e) {
            log.error("Error finding customer by id: {}", e.getMessage());
            throw new DataNotFoundException("Error finding customer by id in the persistence system");
        }
    }
    @Override
    public Optional<Customer> findByEmail(String email){
        try {
            log.info("Finding customer by email: {}", email);
            Optional<CustomerEntity> customerEntityOptional = dataCustomerRepositoryJpa.findByEmail(email);
            if (customerEntityOptional.isPresent()) {
                log.debug("Customer with email: {} found", email);
                return Optional.of(CustomerMapper.toDomain(customerEntityOptional.get()));
            } else {
                log.debug("Customer with email: {} not found", email);
                return Optional.empty();
            }
        } catch (Exception e) {
            log.error("Error finding customer by email: {}", e.getMessage());
            throw new DataNotFoundException("Error finding customer by email in the persistence system");
        }
    }


}
