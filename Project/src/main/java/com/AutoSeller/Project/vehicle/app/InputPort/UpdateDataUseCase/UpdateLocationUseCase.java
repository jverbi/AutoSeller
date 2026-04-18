package com.AutoSeller.Project.vehicle.app.InputPort.UpdateDataUseCase;

import java.util.UUID;

import com.AutoSeller.Project.vehicle.app.Dto.LocationDto.LocationDto;

public interface UpdateLocationUseCase {
    void updateLocation(UUID vehicleId, LocationDto dto);
}
