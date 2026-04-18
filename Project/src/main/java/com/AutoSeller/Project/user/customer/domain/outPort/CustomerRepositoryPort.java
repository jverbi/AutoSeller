package com.AutoSeller.Project.user.customer.domain.outPort;

import java.util.Optional;
import java.util.UUID;

import com.AutoSeller.Project.user.customer.domain.Customer;

public interface CustomerRepositoryPort  {
    
    void saveCustomer(Customer customer);
    boolean existsByEmail(String email);
    boolean existsByIdentification(String identification);
    Optional<Customer> findById(UUID id);
    Optional<Customer> findByEmail(String email);
    
}
