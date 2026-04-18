package com.AutoSeller.Project.user.dtoCommon;

import com.AutoSeller.Project.user.valueObject.Address.Province;

public record AddressDto(
    Province province,
    String city,
    String zipCode,
    String street,
    String numberStreet,
    Integer flat,
    String door
) {
    
}
