package com.AutoSeller.Project.user.customer.app.Service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.user.customer.app.inputPort.GetCustomerInputPort;
import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.domain.outPort.CustomerRepositoryPort;

@Service
public class GetCustomerService implements GetCustomerInputPort{

    private final CustomerRepositoryPort customerRepository;

    public GetCustomerService(CustomerRepositoryPort customerRepository){
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer getCustomerData(UUID customerId){
        return customerRepository.findById(customerId)
               .orElseThrow(() -> new DataNotFoundException("Customer not found with ID: " + customerId));

    }
    
}
