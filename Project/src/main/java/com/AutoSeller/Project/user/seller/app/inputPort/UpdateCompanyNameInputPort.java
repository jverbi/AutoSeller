package com.AutoSeller.Project.user.seller.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.seller.app.SellerDto.CompanyNameDto;

public interface UpdateCompanyNameInputPort {
    void updateCompanyName(UUID sellerId, String password, CompanyNameDto companyName);
}
