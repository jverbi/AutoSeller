package com.AutoSeller.Project.user.customer.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.dtoCommon.UpdateEmailDto;
import com.AutoSeller.Project.user.valueObject.Password;

public interface UpdateEmailInputPort {
    void updateEmail(UUID id, UpdateEmailDto email, Password password);

}
