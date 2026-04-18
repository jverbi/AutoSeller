package com.AutoSeller.Project.vehicle.app.Dto.ConditionsVehicleDto;

import com.AutoSeller.Project.vehicle.domain.ConditionsVehicle.*;
import jakarta.validation.constraints.*;

public record ConditionsVehicleDto(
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
