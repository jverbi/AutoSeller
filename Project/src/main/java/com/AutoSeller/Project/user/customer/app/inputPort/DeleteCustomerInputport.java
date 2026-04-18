package com.AutoSeller.Project.user.customer.app.inputPort;

import java.util.UUID;

public interface DeleteCustomerInputport {
    void deleteCustomer(UUID customerId, String password);
}
