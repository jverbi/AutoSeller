package com.AutoSeller.Project.user.customer.infrastructure.Controller.DtoRequest;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record RateSellerRequest(
    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating must be at most 5")
    int rating
) {}
