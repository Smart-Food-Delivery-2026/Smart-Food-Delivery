package org.example.service;

import org.example.Entities.Bill;
import org.example.Entities.ExpressOrder;
import org.example.Entities.Order;

public class BillingService {

    private final DeliveryFeeStrategy feeStrategy;
    private final PricingStrategy pricingStrategy;

    public BillingService(DeliveryFeeStrategy feeStrategy) {
        this(feeStrategy, new NormalPricing());
    }
    public BillingService(DeliveryFeeStrategy feeStrategy, PricingStrategy pricingStrategy) {
        if (feeStrategy == null) { throw new IllegalArgumentException("Fee strategy can not be null"); }
        if (pricingStrategy == null) { throw new IllegalArgumentException("Pricing strategy can not be null"); }
        this.feeStrategy = feeStrategy;
        this.pricingStrategy = pricingStrategy;
    }

    public double calculateDeliveryFee(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order can not be null.");
        }

        double baseFee = feeStrategy.calculateFee(order.getDeliveryDistanceKm());

        double adjustedFee = pricingStrategy.adjustDeliveryFee(baseFee);

        if (order instanceof ExpressOrder) {
            ExpressDeliveryPricing expressPricing = new ExpressDeliveryPricing();
            adjustedFee = expressPricing.adjustDeliveryFee(adjustedFee);
        }

        return adjustedFee;
    }

    public Bill createBill(Order order) {
        double deliveryFee = calculateDeliveryFee(order);
        double itemsTotal = order.calculateTotal();
        double discount = Math.max(0.0, Math.min(pricingStrategy.calculateDiscount(itemsTotal), itemsTotal));
        return new Bill(order.getOrderId(), itemsTotal, discount, deliveryFee);    }
}