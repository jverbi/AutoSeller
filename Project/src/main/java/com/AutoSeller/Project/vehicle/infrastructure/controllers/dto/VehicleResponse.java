package com.AutoSeller.Project.vehicle.infrastructure.controllers.dto;

import java.math.BigDecimal;
import java.util.UUID;

import com.AutoSeller.Project.vehicle.domain.Vehicle;
import com.AutoSeller.Project.vehicle.domain.BusinessAttributes.AdStatusEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BodyTypeEnum;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BrandEnum;

public record VehicleResponse(
    UUID vehicleId,
    BrandEnum brand,
    String model,
    int year,
    BigDecimal price,
    BodyTypeEnum bodyType,
    String licensePlate,
    String fuelType,
    int mileage,
    int power,
    String province,
    String city,
    String color,
    AdStatusEnum adStatus
) {
    public static VehicleResponse from(Vehicle v) {
        return new VehicleResponse(
            v.getVehicleId(),
            v.getVehicleInfo().brand(),
            v.getVehicleInfo().model().model(),
            v.getVehicleInfo().yearManufacture().yearManufacture(),
            v.getVehicleInfo().price().price(),
            v.getVehicleInfo().bodyType(),
            v.getVehicleInfo().licensePlate().licensePlate(),
            v.getSpecification().fuelType().name(),
            v.getSpecification().mileage().mileage(),
            v.getSpecification().power().cv(),
            v.getLocation().province().name(),
            v.getLocation().city(),
            v.getEquipment().color(),
            v.getBusinessAttributes().status()
        );
    }
}
