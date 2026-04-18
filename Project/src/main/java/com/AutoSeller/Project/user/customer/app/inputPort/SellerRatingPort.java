package com.AutoSeller.Project.user.customer.app.inputPort;

import java.util.UUID;

public interface SellerRatingPort {
    void addRatingToSeller(UUID sellerId, int rating);
}
