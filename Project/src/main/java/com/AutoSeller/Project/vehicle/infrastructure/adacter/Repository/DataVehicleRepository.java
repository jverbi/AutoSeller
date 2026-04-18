package com.AutoSeller.Project.vehicle.infrastructure.adacter.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.AutoSeller.Project.Exception.DataNotFoundException;
import com.AutoSeller.Project.Exception.SaveDataException;
import com.AutoSeller.Project.user.valueObject.Address.Province;
import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.AdStatusEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.ConditionEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.EnvironmentalLabelEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.MaintenanceBookEnum;
import com.AutoSeller.Project.vehicle.domain.OutPort.VehicleRepositoryPort;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.EngineDisplacement;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.FuelTypeEnum;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.Power;
import com.AutoSeller.Project.vehicle.domain.TechnicalSpecifications.TractionEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BodyTypeEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BrandEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.LicensePlate;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.Model;
import com.AutoSeller.Project.vehicle.infrastructure.adacter.Mapper.VehiclePersistenceMapper;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class DataVehicleRepository implements VehicleRepositoryPort {

    private final JpaVehicleRepository jpa;
    private final VehiclePersistenceMapper mapper;

    public DataVehicleRepository(JpaVehicleRepository jpa, VehiclePersistenceMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public void saveVehicle(Vehicle vehicle) {
        try {
            log.info("Saving vehicle with id: {}", vehicle.getVehicleId());
            jpa.save(mapper.toEntity(vehicle));
        } catch (Exception e) {
            log.error("Error saving vehicle: {}", e.getMessage());
            throw new SaveDataException("Vehicle could not be saved", e);
        }
    }

    @Override
    public boolean existById(UUID vehicleId) {
        return jpa.existsById(vehicleId);
    }

    @Override
    public void deleteById(UUID vehicleId) {
        jpa.deleteById(vehicleId);
    }

    @Override
    public Optional<Vehicle> findById(UUID vehicleId) {
        try {
            return jpa.findById(vehicleId).map(mapper::toDomain);
        } catch (Exception e) {
            log.error("Error finding vehicle by id: {}", e.getMessage());
            throw new DataNotFoundException("Error finding vehicle with id: " + vehicleId);
        }
    }

    @Override
    public Optional<Vehicle> findByLicensePlate(LicensePlate licensePlate) {
        return jpa.findByLicensePlate(licensePlate.licensePlate()).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByBrand(BrandEnum brand, Pageable pageable) {
        return jpa.findByBrand(brand.name(), pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByModel(Model model, Pageable pageable) {
        return jpa.findByModel(model.model(), pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByPrice(BigDecimal min, BigDecimal max, Pageable pageable) {
        return jpa.findByPriceBetween(min, max, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByYearBetween(Integer startYear, Integer endYear, Pageable pageable) {
        return jpa.findByYearManufactureBetween(startYear, endYear, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByBodyType(BodyTypeEnum bodyType, Pageable pageable) {
        return jpa.findByBodyType(bodyType, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByFuelType(FuelTypeEnum fuelType, Pageable pageable) {
        return jpa.findByFuelType(fuelType.name(), pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByTraction(TractionEnum traction, Pageable pageable) {
        return jpa.findByTraction(traction.name(), pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByMileageLessThan(Integer maxMileage, Pageable pageable) {
        return jpa.findByMileageLessThanEqual(maxMileage, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByPower(Power power, Pageable pageable) {
        return jpa.findByPowerGreaterThanEqual(power.cv(), pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByDisplacement(EngineDisplacement displacement, Pageable pageable) {
        return jpa.findByDisplacementCCGreaterThanEqual(displacement.cc(), pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByProvince(Province province, String city, String zipCode, Pageable pageable) {
        return jpa.findByProvinceAndCityAndZipCode(province, city, zipCode, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByCity(String city, Pageable pageable) {
        return jpa.findByCity(city, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByColor(String color, Pageable pageable) {
        return jpa.findByColorIgnoreCase(color, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByCondition(ConditionEnum condition, Pageable pageable) {
        return jpa.findByVehicleCondition(condition, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByMaintenanceBook(MaintenanceBookEnum maintenanceBook, Pageable pageable) {
        return jpa.findByMaintenanceBook(maintenanceBook, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByEnvironmentalLabel(EnvironmentalLabelEnum environmentalLabel, Pageable pageable) {
        return jpa.findByEnvironmentalLabel(environmentalLabel, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByAdStatus(AdStatusEnum adStatus, Pageable pageable) {
        return jpa.findByAdStatus(adStatus, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Vehicle> findByPublishedAfter(LocalDateTime date, Pageable pageable) {
        return jpa.findByPublishedDateAfter(date, pageable).map(mapper::toDomain);
    }
}
