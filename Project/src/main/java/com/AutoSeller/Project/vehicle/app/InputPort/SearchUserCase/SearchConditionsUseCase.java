package com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.ConditionEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.EnvironmentalLabelEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.MaintenanceBookEnum;

public interface SearchConditionsUseCase {
    Page<Vehicle> byCondition(ConditionEnum condition, Pageable pageable);
    Page<Vehicle> byMaintenanceBook(MaintenanceBookEnum maintenanceBook, Pageable pageable);
    Page<Vehicle> byEnvironmentalLabel(EnvironmentalLabelEnum label, Pageable pageable);
    Page<Vehicle> byMileageLessThan(Integer maxMileage, Pageable pageable);
}
