package com.AutoSeller.Project.user.customer.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.dtoCommon.AddressDto;

public interface UpdateAddressInputPort {
    void updateAddress(UUID customerId, AddressDto address);
}
