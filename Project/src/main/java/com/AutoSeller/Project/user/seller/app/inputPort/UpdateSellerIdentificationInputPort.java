package com.AutoSeller.Project.user.seller.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.dtoCommon.IdentificationDto;

public interface UpdateSellerIdentificationInputPort {
    
    void updateIdentification(UUID id,String password, IdentificationDto identification);
}
