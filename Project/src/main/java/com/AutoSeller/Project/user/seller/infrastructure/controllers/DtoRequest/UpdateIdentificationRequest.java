package com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest;

import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;
import jakarta.validation.constraints.*;

public record UpdateIdentificationRequest(
    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 60)
    String password,

    @NotNull(message = "Identification type is required")
    IdentificationTypeEnum identificationType,

    @NotBlank(message = "Identification number is required")
    String identificationNumber
) {}
