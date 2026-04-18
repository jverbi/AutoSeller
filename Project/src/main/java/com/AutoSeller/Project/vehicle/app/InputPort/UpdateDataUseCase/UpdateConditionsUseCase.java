package com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase;

import java.util.UUID;

import com.AutoSeller.Project.vehicle.app.Dto.ConditionsVehicleDto.ConditionsVehicleDto;

public interface UpdateConditionsUseCase {
    void updateConditions(UUID vehicleId, ConditionsVehicleDto dto);
}
