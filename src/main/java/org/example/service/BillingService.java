package org.example.service;

import org.example.Entities.Bill;
import org.example.Entities.Order;

public class BillingService {

    private final DeliveryFeeStrategy feeStrategy;

    public BillingService(DeliveryFeeStrategy feeStrategy) {
        if (feeStrategy == null) { throw new IllegalArgumentException("Fee strategy can not be null"); }
        this.feeStrategy = feeStrategy;
    }

    public double calculateDeliveryFee(Order order) {
        if (order == null) { throw new IllegalArgumentException("Order can not be null."); }
        return feeStrategy.calculateFee(order.getDeliveryDistanceKm());
    }

    public Bill createBill(Order order) {
        double deliveryFee = calculateDeliveryFee(order);
        return new Bill(order.getOrderId(), order.calculateTotal(), deliveryFee);
    }
}