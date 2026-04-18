package com.AutoSeller.Project.user.customer.app.dtoCustomer;

import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;

public record RegisterCustomerDto(
    IdentificationDto identification,
    String name,
    String lastName,
    String email,
    String phoneNumber,
    AddressDto address,
    String password
) {
    
}
