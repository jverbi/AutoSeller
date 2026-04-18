package com.AutoSeller.Project.user.customer.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;

public interface UpdateIdentificationInputPort {
    
    void updateIdentification(UUID id,String password, IdentificationDto identification);
}
