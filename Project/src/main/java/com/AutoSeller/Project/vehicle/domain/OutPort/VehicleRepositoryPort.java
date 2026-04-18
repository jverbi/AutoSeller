package com.AutoSeller.Project.vehicle.domain.OutPort;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.AutoSeller.Project.user.valueObject.Address.Province;
import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.AdStatusEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.ConditionEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.EnvironmentalLabelEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.MaintenanceBookEnum;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.EngineDisplacement;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.FuelTypeEnum;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.Power;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.TractionEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BodyTypeEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BrandEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.LicensePlate;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.Model;

public interface VehicleRepositoryPort {
    
    void saveVehicle(Vehicle vehicle);
    boolean existById(UUID vehicleId);
    Optional<Vehicle> findByLicensePlate(LicensePlate licensePlate);
    Optional<Vehicle> findById(UUID vehicleId);
    void deleteById(UUID vehicleId);

    Page<Vehicle> findByBodyType(BodyTypeEnum bodyType, Pageable pageable);
    Page<Vehicle> findByBrand(BrandEnum brand, Pageable pageable);
    Page<Vehicle> findByModel(Model model, Pageable pageable);
    Page<Vehicle> findByPrice(BigDecimal min, BigDecimal max, Pageable pageable);
    Page<Vehicle> findByYearBetween(Integer startYear, Integer endYear, Pageable pageable);

    Page<Vehicle> findByDisplacement(EngineDisplacement displacement, Pageable pageable);
    Page<Vehicle> findByFuelType(FuelTypeEnum fuelType, Pageable pageable);
    Page<Vehicle> findByMileageLessThan(Integer maxMileage, Pageable pageable);
    Page<Vehicle> findByPower(Power power, Pageable pageable);
    Page<Vehicle> findByTraction(TractionEnum traction, Pageable pageable);

    Page<Vehicle> findByProvince(Province province, String city, String zipCode, Pageable pageable);
    Page<Vehicle> findByCity(String city,Pageable pageable);

    Page<Vehicle> findByColor(String Color, Pageable pageable);

    Page<Vehicle> findByCondition(ConditionEnum condition, Pageable pageable);
    Page<Vehicle> findByMaintenanceBook(MaintenanceBookEnum maintenanceBook, Pageable pageable);
    Page<Vehicle> findByEnvironmentalLabel (EnvironmentalLabelEnum environmentalLabel, Pageable pageable);
    
    Page<Vehicle> findByAdStatus(AdStatusEnum adStatus, Pageable pageable);
    Page<Vehicle> findByPublishedAfter(LocalDateTime date, Pageable pageable);

}
