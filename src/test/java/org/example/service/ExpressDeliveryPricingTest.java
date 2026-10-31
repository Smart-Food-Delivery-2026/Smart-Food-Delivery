package org.example.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExpressDeliveryPricingTest {

    @Test
    void defaultConstructor_ShouldAddThree() {
        assertEquals(23.0, new ExpressDeliveryPricing().adjustDeliveryFee(20.0), 0.001);
    }

    @Test
    void negativeExtraFee_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new ExpressDeliveryPricing(-5.0));
    }

    @Test
    void deliveryFee_ShouldIncludeExtraFee() {
        assertEquals(23.0, new ExpressDeliveryPricing(3.0).adjustDeliveryFee(20.0), 0.001);
    }

    @Test
    void discount_ShouldBeZero() {
        assertEquals(0.0, new ExpressDeliveryPricing(3.0).calculateDiscount(50.0), 0.001);
    }
}