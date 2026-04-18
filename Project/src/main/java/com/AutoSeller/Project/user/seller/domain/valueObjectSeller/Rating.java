package com.AutoSeller.Project.user.seller.domain.valueObjectSeller;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.AutoSeller.Project.Exception.ValidationObjectException;

public record Rating(BigDecimal totalPoints, int numberOfRatings) {

    public Rating {
        if (totalPoints == null || totalPoints.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationObjectException("Total points must be >= 0");
        }
        if (numberOfRatings < 0) {
            throw new ValidationObjectException("Number of ratings cannot be negative");
        }
    }

    public BigDecimal average() {
        if (numberOfRatings == 0) {
            return BigDecimal.ZERO.setScale(2);
        }

        return totalPoints
                .divide(BigDecimal.valueOf(numberOfRatings), 2, RoundingMode.HALF_UP);
    }

    public Rating addRating(int newRating) {
        if (newRating < 1 || newRating > 5) {
            throw new ValidationObjectException("Rating must be between 1 and 5");
        }

        BigDecimal updatedTotal = this.totalPoints.add(BigDecimal.valueOf(newRating));
        int updatedCount = this.numberOfRatings + 1;

        return new Rating(updatedTotal, updatedCount);
    }

    public static Rating defaultRating() {
        return new Rating(BigDecimal.ZERO, 0);
    }
}

