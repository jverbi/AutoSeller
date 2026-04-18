package com.AutoSeller.Project.user.seller.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.dtoCommon.AddressDto;

public interface UpdateSellerAddressInputPort {
    void updateAddress(UUID sellerId, AddressDto address);
}
