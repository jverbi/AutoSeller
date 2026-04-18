package com.AutoSeller.Project.user.seller.app.inputPort;

import java.util.UUID;

import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;

public interface UpdateTypeSellerInputPort {
    
    void updateTypeSeller(UUID id, String password, TypeSeller typeSeller);
}
