package org.example.service;

import java.time.LocalTime;

public class PeakHourPricing implements PricingStrategy {
    public static final double DEFAULT_MULTIPLIER = 1.5;
    private static final LocalTime PEAK_START = LocalTime.of(12, 0);
    private static final LocalTime PEAK_END = LocalTime.of(17, 0);

    private final TimeProvider timeProvider;
    private final double multiplier;

    public PeakHourPricing(TimeProvider timeProvider) {
        this(timeProvider, DEFAULT_MULTIPLIER);
    }

    public PeakHourPricing(TimeProvider timeProvider, double multiplier) {
        if (timeProvider == null) {throw new IllegalArgumentException("Time provider can not be null");}
        if (multiplier < 1) {throw new IllegalArgumentException("Multiplier must be at least 1");}
        this.timeProvider = timeProvider;
        this.multiplier = multiplier;
    }

    @Override
    public double adjustDeliveryFee(double baseDeliveryFee) {
        LocalTime now = timeProvider.now().toLocalTime();
        boolean peak = !now.isBefore(PEAK_START) && now.isBefore(PEAK_END);
        return peak ? baseDeliveryFee * multiplier : baseDeliveryFee;
    }

    @Override
    public double calculateDiscount(double itemsTotal) {
        return 0.0;
    }
}