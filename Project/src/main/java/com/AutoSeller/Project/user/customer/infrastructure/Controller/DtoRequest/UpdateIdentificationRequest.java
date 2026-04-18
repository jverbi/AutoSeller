package com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest;

import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;
import jakarta.validation.constraints.*;

public record UpdateIdentificationRequest(
    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 60, message = "Password must be between 8 and 60 characters")
    String password,

    @NotNull(message = "Identification type is required")
    IdentificationTypeEnum identificationType,

    @NotBlank(message = "Identification number is required")
    String identificationNumber
) {}
