package com.AutoSeller.Project.vehicle.app.Service.SearchDataService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.AutoSeller.Project.user.valueObject.Address.Province;
import com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase.SearchLocationAndStyleUseCase;
import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;

@Service
@Transactional(readOnly = true)
public class SearchLocationAndStyleService implements SearchLocationAndStyleUseCase {

    private final VehicleRepositoryPort repository;

    public SearchLocationAndStyleService(VehicleRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Page<Vehicle> byProvince(Province province, String city, String zipCode, Pageable pageable) {
        return repository.findByProvince(province, city, zipCode, pageable);
    }

    @Override
    public Page<Vehicle> byCity(String city, Pageable pageable) {
        return repository.findByCity(city, pageable);
    }

    @Override
    public Page<Vehicle> byColor(String color, Pageable pageable) {
        return repository.findByColor(color, pageable);
    }
}
