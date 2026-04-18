package com.AutoSeller.Project.user.seller.infrastructure.controllers.DtoRequest;

import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.TypeSeller;
import com.AutoSeller.Project.user.valueObject.IdentificationTypeEnum;
import jakarta.validation.constraints.*;

public record RegisterSellerRequest(
    @NotNull(message = "Seller type is required")
    TypeSeller typeSeller,

    String companyName,
    String taxId,

    @NotNull(message = "Identification type is required")
    IdentificationTypeEnum identificationType,

    @NotBlank(message = "Identification number is required")
    String identificationNumber,

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50)
    String name,

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50)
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
    @Size(min = 8, max = 60)
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
        message = "Password must contain uppercase, lowercase, digit and special character"
    )
    String password
) {}
