package com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase;

import java.util.UUID;

import com.AutoSeller.Project.vehicle.app.Dto.BusinessAttributesDto.BusinessAttributesDto;

public interface UpdateBusinessAttributesUseCase {
    void updateBusinessAttributes(UUID vehicleId, BusinessAttributesDto bussinesDto);
}
