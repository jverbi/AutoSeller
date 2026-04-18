package com.AutoSeller.Project.vehicle.app.Dto.VehicleInfoDto;

import java.math.BigDecimal;
import com.AutoSeller.Project.vehicle.domain.VehicleInfo.BodyTypeEnum;
import jakarta.validation.constraints.*;

public record VehicleInfoDto(
    @NotBlank(message = "Brand is required")
    String brand,

    @NotBlank(message = "Model is required")
    String model,

    @Min(value = 1900, message = "Year of manufacture must be 1900 or later")
    int yearManufacture,

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    BigDecimal price,

    @NotNull(message = "Body type is required")
    BodyTypeEnum bodyType,

    @NotBlank(message = "License plate is required")
    String licensePlate
) {}
