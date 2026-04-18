package com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.EngineDisplacement;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.FuelTypeEnum;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.Power;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.TractionEnum;

public interface SearchTechnicalSpecsUseCase {
    Page<Vehicle> byDisplacement(EngineDisplacement displacement, Pageable pageable);
    Page<Vehicle> byFuelType(FuelTypeEnum fuelType, Pageable pageable);
    Page<Vehicle> byPower(Power power, Pageable pageable);
    Page<Vehicle> byTraction(TractionEnum traction, Pageable pageable);
}
