package com.AutoSeller.Project.user.seller.app.SellerDto;

import com.AutoSeller.Project.user.dtoCommon.AddressDto;
import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;

public record RegisterSellerDto(
    TypeSeller typeSeller,
    String companyName,
    TaxDto tax,
    AddressDto address,
    String phoneNumber,
    String email,
    String adminName,
    String adminLastName,
    IdentificationDto adminIdentification,
    String password

) {
    
}
