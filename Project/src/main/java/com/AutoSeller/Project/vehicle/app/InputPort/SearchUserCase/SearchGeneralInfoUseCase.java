package com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BodyTypeEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BrandEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.Model;

public interface SearchGeneralInfoUseCase {
    Page<Vehicle> byBrand(BrandEnum brand, Pageable pageable);
    Page<Vehicle> byModel(Model model, Pageable pageable);
    Page<Vehicle> byPriceRange(BigDecimal min, BigDecimal max, Pageable pageable);
    Page<Vehicle> byYearRange(Integer startYear, Integer endYear, Pageable pageable);
    Page<Vehicle> byBodyType(BodyTypeEnum bodyType, Pageable pageable);
}
