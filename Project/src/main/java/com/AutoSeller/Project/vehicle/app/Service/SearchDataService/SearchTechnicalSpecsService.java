package com.AutoSeller.Project.vehicle.app.Service.SearchDataService;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase.SearchTechnicalSpecsUseCase;
import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.EngineDisplacement;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.FuelTypeEnum;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.Power;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.TractionEnum;


@Service
@Transactional(readOnly = true)
public class SearchTechnicalSpecsService implements SearchTechnicalSpecsUseCase {

    private final VehicleRepositoryPort repository;

    public SearchTechnicalSpecsService(VehicleRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Page<Vehicle> byDisplacement(EngineDisplacement displacement, Pageable pageable) {
        return repository.findByDisplacement(displacement, pageable);
    }

    @Override
    public Page<Vehicle> byFuelType(FuelTypeEnum fuelType, Pageable pageable) {
        return repository.findByFuelType(fuelType, pageable);
    }

    @Override
    public Page<Vehicle> byPower(Power power, Pageable pageable) {
        return repository.findByPower(power, pageable);
    }

    @Override
    public Page<Vehicle> byTraction(TractionEnum traction, Pageable pageable) {
        return repository.findByTraction(traction, pageable);
    }
}