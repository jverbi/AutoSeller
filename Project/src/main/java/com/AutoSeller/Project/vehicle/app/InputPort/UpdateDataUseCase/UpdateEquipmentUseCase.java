package com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase;

import java.util.UUID;

import com.AutoSeller.Project.vehicle.app.Dto.EquipmentComfortDto.EquipmentComfortDto;

public interface UpdateEquipmentUseCase {
    void updateEquipment(UUID vehicleId, EquipmentComfortDto dto);
}
