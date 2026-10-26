package org.example.service;

public class DistanceBasedDeliveryFee implements DeliveryFeeStrategy {

    private final double baseFee;
    private final double feePerKm;

    public DistanceBasedDeliveryFee(double baseFee, double feePerKm) {
        if (baseFee < 0 || feePerKm < 0) {
            throw new IllegalArgumentException("Fees can not be negative");
        }
        this.baseFee = baseFee;
        this.feePerKm = feePerKm;
    }

    @Override
    public double calculateFee(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }
        return baseFee+(feePerKm*distanceKm);
    }
}