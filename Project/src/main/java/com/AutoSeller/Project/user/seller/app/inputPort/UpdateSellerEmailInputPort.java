package com.AutoSeller.Project.user.seller.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.dtoCommon.UpdateEmailDto;


public interface UpdateSellerEmailInputPort {
    void updateEmail(UUID id, UpdateEmailDto email, String password);

}
