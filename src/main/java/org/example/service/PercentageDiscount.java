package org.example.service;

public class PercentageDiscount implements DiscountStrategy {

    private final double percent;

    public PercentageDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Percent must be between 0 and 100.");
        }
        this.percent = percent;
    }

    @Override
    public double calculateDiscount(double itemsTotal) {
        if (itemsTotal < 0) {
            throw new IllegalArgumentException("Items total can not be negative.");
        }
        return itemsTotal * percent / 100.0;
    }
}