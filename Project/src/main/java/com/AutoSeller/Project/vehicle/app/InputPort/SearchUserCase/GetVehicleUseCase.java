package com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.AdStatusEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.LicensePlate;

public interface GetVehicleUseCase {
    Optional<Vehicle> byId(UUID id);
    Optional<Vehicle> byLicensePlate(LicensePlate licensePlate);
    Page<Vehicle> byAdStatus(AdStatusEnum status, Pageable pageable);
    Page<Vehicle> recentlyPublished(LocalDateTime date, Pageable pageable);
}
