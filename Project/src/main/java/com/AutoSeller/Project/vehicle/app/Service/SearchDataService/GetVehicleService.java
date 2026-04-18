package com.AutoSeller.Project.vehicle.app.Service.SearchDataService;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase.GetVehicleUseCase;
import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.AdStatusEnum;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.LicensePlate;


@Service
@Transactional(readOnly = true)
public class GetVehicleService implements GetVehicleUseCase {

    private final VehicleRepositoryPort repository;

    public GetVehicleService(VehicleRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Vehicle> byId(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Optional<Vehicle> byLicensePlate(LicensePlate licensePlate) {
        return repository.findByLicensePlate(licensePlate);
    }

    @Override
    public Page<Vehicle> byAdStatus(AdStatusEnum status, Pageable pageable) {
        return repository.findByAdStatus(status, pageable);
    }

    @Override
    public Page<Vehicle> recentlyPublished(LocalDateTime date, Pageable pageable) {
        return repository.findByPublishedAfter(date, pageable);
    }
}

