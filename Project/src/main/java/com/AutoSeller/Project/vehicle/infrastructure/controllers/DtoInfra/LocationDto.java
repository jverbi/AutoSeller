package com.AutoSeller.Project.vehicle.infrastructure.controllers.DtoInfra;

import com.AutoSeller.Project.user.valueObject.Address.Province;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record LocationDto(
    @NotNull(message = "Province is required")
    Province province,

    @NotBlank(message = "City is required")
    String city,

    @NotBlank(message = "Zip code is required")
    @Pattern(regexp = "\\d{5}", message = "Zip code must be exactly 5 digits")
    String zipCode
) {}