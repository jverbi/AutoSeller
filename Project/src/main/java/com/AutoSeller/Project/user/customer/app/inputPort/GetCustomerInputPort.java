package com.AutoSeller.Project.user.customer.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.customer.domain.Customer;

public interface GetCustomerInputPort {
    Customer getCustomerData(UUID customerId);
}
