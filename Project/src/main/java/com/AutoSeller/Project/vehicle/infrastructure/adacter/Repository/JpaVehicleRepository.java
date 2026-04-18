package com.AutoSeller.Project.vehicle.infrastructure.adacter.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AutoSeller.Project.user.valueObject.Address.Province;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.AdStatusEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.ConditionEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.EnvironmentalLabelEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.MaintenanceBookEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BodyTypeEnum;
import com.AutoSeller.Project.vehicle.infrastructure.Entity.VehicleEntity;

@Repository
public interface JpaVehicleRepository extends JpaRepository<VehicleEntity, UUID> {

    Optional<VehicleEntity> findByLicensePlate(String licensePlate);

    // Info general
    Page<VehicleEntity> findByBrand(String brand, Pageable pageable);
    Page<VehicleEntity> findByModel(String model, Pageable pageable);
    Page<VehicleEntity> findByPriceBetween(BigDecimal min, BigDecimal max, Pageable pageable);
    Page<VehicleEntity> findByYearManufactureBetween(Integer start, Integer end, Pageable pageable);
    Page<VehicleEntity> findByBodyType(BodyTypeEnum bodyType, Pageable pageable);

    // Especificaciones técnicas
    Page<VehicleEntity> findByFuelType(String fuelType, Pageable pageable);
    Page<VehicleEntity> findByTraction(String traction, Pageable pageable);
    Page<VehicleEntity> findByMileageLessThanEqual(Integer maxMileage, Pageable pageable);
    Page<VehicleEntity> findByPowerGreaterThanEqual(int minPower, Pageable pageable);
    Page<VehicleEntity> findByDisplacementCCGreaterThanEqual(int minCC, Pageable pageable);

    // Ubicación
    Page<VehicleEntity> findByProvinceAndCityAndZipCode(Province province, String city, String zipCode, Pageable pageable);
    Page<VehicleEntity> findByCity(String city, Pageable pageable);
    Page<VehicleEntity> findByColorIgnoreCase(String color, Pageable pageable);

    // Condiciones
    Page<VehicleEntity> findByVehicleCondition(ConditionEnum condition, Pageable pageable);
    Page<VehicleEntity> findByMaintenanceBook(MaintenanceBookEnum maintenanceBook, Pageable pageable);
    Page<VehicleEntity> findByEnvironmentalLabel(EnvironmentalLabelEnum environmentalLabel, Pageable pageable);

    // Negocio
    Page<VehicleEntity> findByAdStatus(AdStatusEnum adStatus, Pageable pageable);
    Page<VehicleEntity> findByPublishedDateAfter(LocalDateTime date, Pageable pageable);
}
