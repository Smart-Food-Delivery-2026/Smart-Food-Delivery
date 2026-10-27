package org.example.service;

public class PromotionalPricing implements PricingStrategy {
    public static final double DEFAULT_PROMO_PERCENT = 10.0;
    private final DiscountStrategy discountStrategy;

    public PromotionalPricing() {
        this(new PercentageDiscount(DEFAULT_PROMO_PERCENT));
    }

    public PromotionalPricing(DiscountStrategy discountStrategy) {
        if (discountStrategy == null) { throw new IllegalArgumentException("Discount strategy can not be null.");}
        this.discountStrategy = discountStrategy;
    }

    @Override
    public double adjustDeliveryFee(double baseDeliveryFee) {
        return baseDeliveryFee;
    }

    @Override
    public double calculateDiscount(double itemsTotal) {
        return discountStrategy.calculateDiscount(itemsTotal);
    }
}