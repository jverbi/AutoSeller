package com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdateEmailRequest(

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 20, message = "Password must be between 8 and 20 characters")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$", 
    message = "Password must be at least 8 characters long and contain both letters and numbers")
    String password,
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid: Example@email.com")
    String email
) {
    
}
