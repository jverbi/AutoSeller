package com.AutoSeller.Project.user.seller.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.dtoCommon.UpdatePasswordDto;

public interface UpdateSellerPasswordInputPort {
    void updatePassword(UUID id, UpdatePasswordDto password);
}
