package com.AutoSeller.Project.vehicle.infrastructure.controllers.DtoInfra;

import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.ConditionEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.EnvironmentalLabelEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.MaintenanceBookEnum;
import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.OwnerNumberEnum;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ConditionsVehicleRequest(
    @NotNull(message = "Condition is required")
    ConditionEnum condition,

    @NotNull(message = "Owner number is required")
    OwnerNumberEnum ownerNumber,

    @NotNull(message = "Maintenance book is required")
    MaintenanceBookEnum maintenanceBook,

    @Min(value = 1, message = "Month must be between 1 and 12")
    @Max(value = 12, message = "Month must be between 1 and 12")
    int month,

    @Min(value = 1900, message = "ITV year must be 1900 or later")
    int year,

    @NotNull(message = "Environmental label is required")
    EnvironmentalLabelEnum environmentalLabel
) {}