package com.AutoSeller.Project.vehicle.app.InputPort.SearchUserCase;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.AutoSeller.Project.user.valueObject.Address.Province;
import com.AutoSeller.Project.vehicle.domain.Vehicle;

public interface SearchLocationAndStyleUseCase {
    Page<Vehicle> byProvince(Province province, String city, String zipCode, Pageable pageable);
    Page<Vehicle> byCity(String city, Pageable pageable);
    Page<Vehicle> byColor(String color, Pageable pageable);
}
