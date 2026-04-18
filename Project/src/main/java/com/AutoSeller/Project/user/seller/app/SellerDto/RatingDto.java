package com.AutoSeller.Project.user.seller.app.SellerDto;

import java.math.BigDecimal;

public record RatingDto(
    BigDecimal totalRating,
    int numberOfRatings
) {
    
}
