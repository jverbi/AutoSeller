package com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase;

import java.util.UUID;

import com.AutoSeller.Project.vehicle.app.Dto.VehicleInfoDto.VehicleInfoDto;

public interface UpdateVehicleInfoUseCase {
    void updateVehicleInfo(UUID id, VehicleInfoDto vehicleInfoDto);
}
