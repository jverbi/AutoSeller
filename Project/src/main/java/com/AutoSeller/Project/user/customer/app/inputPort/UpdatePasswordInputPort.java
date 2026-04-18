package com.AutoSeller.Project.user.customer.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.dtoCommon.UpdatePasswordDto;

public interface UpdatePasswordInputPort {
    void updatePassword(UUID id, UpdatePasswordDto password);
}
