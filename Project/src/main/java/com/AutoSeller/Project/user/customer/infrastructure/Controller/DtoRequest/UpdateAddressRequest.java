package com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public record UpdateAddressRequest(


    @NotBlank(message = "Province is required")
    String province,
    @NotBlank(message = "City is required")
    String city,
    @NotBlank(message = "Zip code is required")
    String zipCode,
    @NotBlank(message = "Street is required")
    String street,
    @NotBlank(message = "Number street is required")
    String numberStreet,
    @PositiveOrZero(message = "Flat must be a positive number or zero")
    Integer flat,
    @NotBlank(message = "Door is required")
    String door
) {
    
}
