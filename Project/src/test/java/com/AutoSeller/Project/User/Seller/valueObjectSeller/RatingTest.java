package com.AutoSeller.Project.User.Seller.valueObjectSeller;


import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.AutoSeller.Project.Exception.ValidationObjectException;
import com.AutoSeller.Project.user.seller.domain.valueObjectSeller.Rating;

class RatingTest {

    

    @Test
    @DisplayName("Rating should not allow negative totalPoints")
    void ratingShouldRejectNegativeTotalPoints() {
        assertThrows(ValidationObjectException.class,
            () -> new Rating(new BigDecimal("-1"), 0));
    }

    @Test
    @DisplayName("Rating should not allow negative numberOfRatings")
    void ratingShouldRejectNegativeNumberOfRatings() {
        assertThrows(ValidationObjectException.class,
            () -> new Rating(BigDecimal.ZERO, -1));
    }

    @Test
    @DisplayName("Rating should allow valid initial values")
    void ratingShouldAllowValidValues() {
        Rating rating = new Rating(new BigDecimal("10"), 2);

        assertEquals(new BigDecimal("10"), rating.totalPoints());
        assertEquals(2, rating.numberOfRatings());
    }

    

    @Test
    @DisplayName("defaultRating should start with 0 points and 0 ratings")
    void defaultRatingShouldBeZero() {
        Rating rating = Rating.defaultRating();

        assertEquals(BigDecimal.ZERO, rating.totalPoints());
        assertEquals(0, rating.numberOfRatings());
        assertEquals(new BigDecimal("0.00"), rating.average());
    }

    

    @Test
    @DisplayName("average should return 0.00 when no ratings exist")
    void averageShouldBeZeroWhenNoRatings() {
        Rating rating = new Rating(BigDecimal.ZERO, 0);

        assertEquals(new BigDecimal("0.00"), rating.average());
    }

    @Test
    @DisplayName("average should calculate correctly with rounding")
    void averageShouldCalculateCorrectly() {
        Rating rating = new Rating(new BigDecimal("7"), 2);

        assertEquals(new BigDecimal("3.50"), rating.average());
    }

    

    @Test
    @DisplayName("addRating should correctly update totalPoints and numberOfRatings")
    void addRatingShouldUpdateValues() {
        Rating rating = new Rating(new BigDecimal("7"), 2);

        Rating updated = rating.addRating(5);

        assertEquals(new BigDecimal("12"), updated.totalPoints());
        assertEquals(3, updated.numberOfRatings());
        assertEquals(new BigDecimal("4.00"), updated.average());
    }

    @Test
    @DisplayName("addRating should reject values outside 1 to 5")
    void addRatingShouldRejectInvalidValues() {
        Rating rating = Rating.defaultRating();

        assertThrows(ValidationObjectException.class, () -> rating.addRating(0));
        assertThrows(ValidationObjectException.class, () -> rating.addRating(6));
        assertThrows(ValidationObjectException.class, () -> rating.addRating(-1));
    }
}
