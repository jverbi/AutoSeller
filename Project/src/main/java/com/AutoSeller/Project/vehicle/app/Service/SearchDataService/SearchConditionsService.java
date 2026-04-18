package com.AutoSeller.Project.vehicle.app.Service.SearchDataService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase.SearchConditionsUseCase;
import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.ConditionEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.EnvironmentalLabelEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.MaintenanceBookEnum;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;

@Service
@Transactional(readOnly = true)
public class SearchConditionsService implements SearchConditionsUseCase {

    private final VehicleRepositoryPort repository;

    public SearchConditionsService(VehicleRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Page<Vehicle> byCondition(ConditionEnum condition, Pageable pageable) {
        return repository.findByCondition(condition, pageable);
    }

    @Override
    public Page<Vehicle> byMaintenanceBook(MaintenanceBookEnum maintenanceBook, Pageable pageable) {
        return repository.findByMaintenanceBook(maintenanceBook, pageable);
    }

    @Override
    public Page<Vehicle> byEnvironmentalLabel(EnvironmentalLabelEnum label, Pageable pageable) {
        return repository.findByEnvironmentalLabel(label, pageable);
    }

    @Override
    public Page<Vehicle> byMileageLessThan(Integer maxMileage, Pageable pageable) {
        return repository.findByMileageLessThan(maxMileage, pageable);
    }
}
