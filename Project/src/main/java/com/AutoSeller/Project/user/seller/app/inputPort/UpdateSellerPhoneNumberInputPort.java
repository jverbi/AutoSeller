package com.AutoSeller.Project.user.seller.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.dtoCommon.UpdatePhoneNumberDto;

public interface UpdateSellerPhoneNumberInputPort {
    void updatePhoneNumber(UUID id, String password, UpdatePhoneNumberDto updatePhoneNumberDto);
}
