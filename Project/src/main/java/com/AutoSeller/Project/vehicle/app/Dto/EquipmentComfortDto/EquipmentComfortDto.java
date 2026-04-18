package com.AutoSeller.Project.vehicle.app.Dto.EquipmentComfortDto;

import java.util.Set;
import com.AutoSeller.Project.vehicle.domain.EquipmentAndComfort.*;
import jakarta.validation.constraints.*;

public record EquipmentComfortDto(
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
