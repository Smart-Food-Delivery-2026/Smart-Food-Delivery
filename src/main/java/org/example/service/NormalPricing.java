package org.example.service;

public class NormalPricing implements PricingStrategy {

    @Override
    public double adjustDeliveryFee(double baseDeliveryFee) {
        return baseDeliveryFee;
    }

    @Override
    public double calculateDiscount(double itemsTotal) {
        return 0.0;
    }
}