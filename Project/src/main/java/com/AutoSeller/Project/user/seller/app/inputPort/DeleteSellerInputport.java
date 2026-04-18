package com.AutoSeller.Project.user.seller.app.inputPort;

import java.util.UUID;

public interface DeleteSellerInputport {
    void deleteSeller(UUID sellerId, String password);
}
