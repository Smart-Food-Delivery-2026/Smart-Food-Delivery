package org.example.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DistanceBasedDeliveryFeeTest {

    private DistanceBasedDeliveryFee strategy;

    @BeforeEach
    void setUp() {
        strategy = new DistanceBasedDeliveryFee(5.0, 1.0);
    }

    @Test
    void zeroDistance_ShouldChargeBaseFeeOnly() {
        assertEquals(5.0, strategy.calculateFee(0), 0.001);
    }

    @Test
    void fee_ShouldIncreaseWithDistance() {
        assertEquals(8, strategy.calculateFee(3), 0.001);
        assertEquals(10.5, strategy.calculateFee(5.5), 0.001);
        assertTrue(strategy.calculateFee(10) > strategy.calculateFee(2));
    }

    @Test
    void negativeDistance_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> strategy.calculateFee(-8));
    }

    @Test
    void negativeFees_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new DistanceBasedDeliveryFee(-5.0, 1.0));
        assertThrows(IllegalArgumentException.class, () -> new DistanceBasedDeliveryFee(5.0, -1.0));
    }
}