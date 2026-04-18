package com.AutoSeller.Project.user.seller.app.SellerDto;

import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;

public record TaxDto(
    TypeSeller typeSeller,
    String taxId
) {
    
}
