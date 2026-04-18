package com.AutoSeller.Project.user.customer.infrastructure.adapter.Mappers;

import com.AutoSeller.Project.user.customer.domain.Customer;
import com.AutoSeller.Project.user.customer.infrastructure.entity.CustomerEntity;
import com.AutoSeller.Project.user.valueObject.Email;
import com.AutoSeller.Project.user.valueObject.Identification;
import com.AutoSeller.Project.user.valueObject.LastName;
import com.AutoSeller.Project.user.valueObject.Name;
import com.AutoSeller.Project.user.valueObject.Password;
import com.AutoSeller.Project.user.valueObject.PhoneNumber;
import com.AutoSeller.Project.user.valueObject.Address.Address;


public class CustomerMapper {
    
    public static CustomerEntity toEntity(Customer customer){

        CustomerEntity customerEntity = new CustomerEntity();
        customerEntity.setCustomerId(customer.getCustomerId());
        customerEntity.setTypeIdentification(customer.getIdentification().type());
        customerEntity.setNumberIdentification(customer.getIdentification().number());
        customerEntity.setName(customer.getName().name());
        customerEntity.setLastName(customer.getLastName().lastName());
        customerEntity.setEmail(customer.getEmail().email());
        customerEntity.setPhoneNumber(customer.getPhoneNumber().number());
        customerEntity.setProvince(customer.getAddress().province());
        customerEntity.setCity(customer.getAddress().city());
        customerEntity.setZipCode(customer.getAddress().zipCode());
        customerEntity.setStreet(customer.getAddress().street());
        customerEntity.setNumberStreet(customer.getAddress().numberStreet());
        customerEntity.setFlat(customer.getAddress().flat());
        customerEntity.setDoor(customer.getAddress().door());
        customerEntity.setPassword(customer.getPassword().password());
        customerEntity.setStatus(customer.getStatus());

        return customerEntity;

    }

    public static Customer toDomain(CustomerEntity customerEntity){
        
        return new Customer(
            customerEntity.getCustomerId(),
            new Identification(
                customerEntity.getTypeIdentification(), 
                customerEntity.getNumberIdentification()
            ),
            new Name(customerEntity.getName()),
            new LastName(customerEntity.getLastName()),
            new Email(customerEntity.getEmail()),
            new PhoneNumber(customerEntity.getPhoneNumber()),
            new Address(
                customerEntity.getProvince(),
                customerEntity.getCity(),
                customerEntity.getZipCode(),
                customerEntity.getStreet(),
                customerEntity.getNumberStreet(),
                customerEntity.getFlat(),
                customerEntity.getDoor()
            ),
            new Password(customerEntity.getPassword()),
            customerEntity.getStatus()
        );
    }
}
