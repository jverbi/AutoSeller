package com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest;

import java.util.UUID;

import com.AutoSeller.Project.user.valueObject.Address.Province;


public record DataCustomerResponse(

    UUID customerId,
    String name,
    String lastName,
    String email,
    String phoneNumber,
    Province province,
    String city,
    String zipCode,
    String street,
    String numberStreet,
    Integer flat,
    String door
    
) {
    
}
