package com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest;

import java.math.BigDecimal;
import java.util.UUID;

import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;
import com.AutoSeller.Project.user.valueObject.Address.Province;




public record DataSellerResponse(

    UUID sellerId,
    TypeSeller typeSeller,
    String companyName,
    String typeCompany,
    String email,
    String phoneNumber,
    Province province,
    String city,
    String zipCode,
    String street,
    String numberStreet,
    Integer flat,
    String door,
    BigDecimal rating
    
) {
    
}
