package org.example.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PercentageDiscountTest {

    @Test
    void tenPercent_ShouldReduceTenPercentOfTotal() {
        assertEquals(5.0, new PercentageDiscount(10).calculateDiscount(50.0), 0.001);
    }

    @Test
    void invalidPercent_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new PercentageDiscount(-10));
        assertThrows(IllegalArgumentException.class, () -> new PercentageDiscount(200));
    }

    @Test
    void negativeTotal_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new PercentageDiscount(10).calculateDiscount(-5));
    }
}
