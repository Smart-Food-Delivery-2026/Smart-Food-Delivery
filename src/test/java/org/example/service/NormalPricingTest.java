package org.example.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NormalPricingTest {
    private final NormalPricing pricing = new NormalPricing();

    @Test
    void deliveryFee_ShouldStayTheSame() {
        assertEquals(8.0, pricing.adjustDeliveryFee(8.0), 0.001);
    }

    @Test
    void discount_ShouldBeZero() {
        assertEquals(0.0, pricing.calculateDiscount(50.0), 0.001);
    }
}