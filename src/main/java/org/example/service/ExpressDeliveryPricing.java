package org.example.service;

public class ExpressDeliveryPricing implements PricingStrategy{
    public static final double DEFAULT_EXTRA_FEE = 3.0;
    private final double extraFee;

    public ExpressDeliveryPricing() {
        this(DEFAULT_EXTRA_FEE);
    }

    public ExpressDeliveryPricing(double extraFee) {
        if (extraFee < 0) {
            throw new IllegalArgumentException("Extra fee can not be negative.");
        }
        this.extraFee = extraFee;
    }

    @Override
    public double adjustDeliveryFee(double baseDeliveryFee) {
        return baseDeliveryFee + extraFee;
    }

    @Override
    public double calculateDiscount(double itemsTotal) {
        return 0.0;
    }
}
