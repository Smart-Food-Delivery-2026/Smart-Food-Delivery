package org.example.service;

public interface PricingStrategy {

    double adjustDeliveryFee(double baseDeliveryFee);
    double calculateDiscount(double itemsTotal);
}
