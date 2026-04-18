package com.AutoSeller.Project.vehicle.app.Service.SearchDataService;

import java.math.BigDecimal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase.SearchGeneralInfoUseCase;
import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.*;

@Service
@Transactional(readOnly = true)
public class SearchGeneralInfoService implements SearchGeneralInfoUseCase {

    private final VehicleRepositoryPort repository;

    public SearchGeneralInfoService(VehicleRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Page<Vehicle> byBrand(BrandEnum brand, Pageable pageable) {
        return repository.findByBrand(brand, pageable);
    }

    @Override
    public Page<Vehicle> byModel(Model model, Pageable pageable) {
        return repository.findByModel(model, pageable);
    }

    @Override
    public Page<Vehicle> byPriceRange(BigDecimal min, BigDecimal max, Pageable pageable) {
        return repository.findByPrice(min, max, pageable);
    }

    @Override
    public Page<Vehicle> byYearRange(Integer startYear, Integer endYear, Pageable pageable) {
        return repository.findByYearBetween(startYear, endYear, pageable);
    }

    @Override
    public Page<Vehicle> byBodyType(BodyTypeEnum bodyType, Pageable pageable) {
        return repository.findByBodyType(bodyType, pageable);
    }
}