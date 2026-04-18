package com.AutoSeller.Project.vehicle.infrastructure.controllers.DtoInfra;

import java.util.Set;

import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.DoorNumberEnum;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.ExtraEnum;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.NumberPlacesEnum;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.UpholsteryEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EquipmentComfortRequest(
    @NotBlank(message = "Color is required")
    String color,

    @NotNull(message = "Upholstery is required")
    UpholsteryEnum upholstery,

    @NotNull(message = "Door number is required")
    DoorNumberEnum doorNumber,

    @NotNull(message = "Number of places is required")
    NumberPlacesEnum numberPlaces,

    Set<ExtraEnum> extras
) {}