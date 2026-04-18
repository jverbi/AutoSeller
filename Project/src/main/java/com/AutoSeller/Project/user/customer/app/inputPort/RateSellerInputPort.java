package com.AutoSeller.Project.user.customer.app.inputPort;

import java.util.UUID;

public interface RateSellerInputPort {
    void rateSeller(UUID customerId, UUID sellerId, int rating);
}
