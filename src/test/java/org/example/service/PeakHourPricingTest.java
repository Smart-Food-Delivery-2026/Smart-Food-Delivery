package org.example.service;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PeakHourPricingTest {

    private TimeProvider timeAt(int hour, int minute) {
        TimeProvider time = mock(TimeProvider.class);
        when(time.now()).thenReturn(LocalDateTime.of(2026, 5, 1, hour, minute));
        return time;
    }

    private PeakHourPricing pricingAt(int hour, int minute) {
        return new PeakHourPricing(timeAt(hour, minute));
    }

    @Test
    void beforePeak_ShouldNotChangeFee() {
        assertEquals(10.0, pricingAt(11, 59).adjustDeliveryFee(10.0), 0.001);
    }

    @Test
    void peakStart_ShouldBeIncluded() {
        assertEquals(15.0, pricingAt(12, 0).adjustDeliveryFee(10.0), 0.001);
    }

    @Test
    void insidePeak_ShouldMultiplyFee() {
        assertEquals(15.0, pricingAt(16, 59).adjustDeliveryFee(10.0), 0.001);
    }

    @Test
    void peakEnd_ShouldBeExcluded() {
        assertEquals(10.0, pricingAt(17, 0).adjustDeliveryFee(10.0), 0.001);
    }

    @Test
    void discount_ShouldBeZero() {
        assertEquals(0.0, pricingAt(13, 0).calculateDiscount(50.0), 0.001);
    }

    @Test
    void pricing_ShouldAskTheTimeProvider() {
        TimeProvider time = timeAt(13, 0);
        new PeakHourPricing(time).adjustDeliveryFee(10.0);
        verify(time, times(1)).now();
    }

    @Test
    void multiplierBelowOne_ShouldThrow() {
        TimeProvider time = mock(TimeProvider.class);
        assertThrows(IllegalArgumentException.class, () -> new PeakHourPricing(time, 0.5));
    }

    @Test
    void nullTimeProvider_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new PeakHourPricing(null));
    }
}