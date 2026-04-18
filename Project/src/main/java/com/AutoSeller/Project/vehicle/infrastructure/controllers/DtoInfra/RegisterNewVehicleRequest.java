package com.AutoSeller.Project.vehicle.infrastructure.controllers.DtoInfra;

import java.util.List;

import com.AutoSeller.Project.vehicle.app.Dto.BusinessAttributesDto.BusinessAttributesDto;
import com.AutoSeller.Project.vehicle.app.Dto.ConditionsVehicleDto.ConditionsVehicleDto;
import com.AutoSeller.Project.vehicle.app.Dto.EquipmentComfortDto.EquipmentComfortDto;
import com.AutoSeller.Project.vehicle.app.Dto.LocationDto.LocationDto;
import com.AutoSeller.Project.vehicle.app.Dto.MultimediaDto.PhotoDto;
import com.AutoSeller.Project.vehicle.app.Dto.MultimediaDto.VideoDto;
import com.AutoSeller.Project.vehicle.app.Dto.TechnicalSpecification.TechnicalSpecificationDto;
import com.AutoSeller.Project.vehicle.app.Dto.VehicleInfoDto.VehicleInfoDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record RegisterNewVehicleRequest(
    @NotNull @Valid
    VehicleInfoDto vehicleInfo,

    @NotNull @Valid
    TechnicalSpecificationDto specifications,

    @NotNull @Valid
    ConditionsVehicleDto conditions,

    @NotNull @Valid
    EquipmentComfortDto equipment,

    @NotEmpty(message = "At least one photo is required")
    @Valid
    List<PhotoDto> photos,

    VideoDto video,  

    @NotNull @Valid
    LocationDto location,

    @NotNull @Valid
    BusinessAttributesDto business
) {}