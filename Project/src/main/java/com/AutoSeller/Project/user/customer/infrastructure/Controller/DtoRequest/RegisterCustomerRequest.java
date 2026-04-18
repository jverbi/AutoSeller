package com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest;

import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;
import jakarta.validation.constraints.*;

public record RegisterCustomerRequest(
    @NotNull(message = "Identification type is required")
    IdentificationTypeEnum identificationType,

    @NotBlank(message = "Identification number is required")
    String identificationNumber,

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    String name,

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    String lastName,

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    String email,

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[6789][0-9]{8}$", message = "Phone number must be a valid Spanish number")
    String phoneNumber,

    @NotBlank(message = "Province is required")
    String province,

    @NotBlank(message = "City is required")
    String city,

    @NotBlank(message = "Zip code is required")
    @Pattern(regexp = "\\d{5}", message = "Zip code must be exactly 5 digits")
    String zipCode,

    @NotBlank(message = "Street is required")
    String street,

    @NotBlank(message = "Street number is required")
    String numberStreet,

    @PositiveOrZero(message = "Flat must be zero or positive")
    Integer flat,

    String door,

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 60, message = "Password must be between 8 and 60 characters")
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
        message = "Password must contain uppercase, lowercase, digit and special character"
    )
    String password
) {}
