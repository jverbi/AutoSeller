package com.AutoSeller.Project.user.customer.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.dtoCommon.UpdatePhoneNumberDto;

public interface UpdatePhoneNumberInputPort {
    void updatePhoneNumber(UUID id, String password, UpdatePhoneNumberDto updatePhoneNumberDto);
}
