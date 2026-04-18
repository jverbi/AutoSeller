package com.AutoSeller.Project.user.seller.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.seller.domain.Seller;

public interface GetSellerInputPort {
    Seller getSellerData(UUID sellerId);
}
