package org.example.Entities;

import java.util.Locale;

public class Bill {

    private final String orderId;
    private final double itemsTotal;
    private final double deliveryFee;

    public Bill(String orderId, double itemsTotal, double deliveryFee) {
        this.orderId = orderId;
        this.itemsTotal = itemsTotal;
        this.deliveryFee = deliveryFee;
    }

    public String getOrderId() { return orderId; }

    public double getItemsTotal() { return itemsTotal; }

    public double getDeliveryFee() { return deliveryFee; }

    public double getFinalTotal() { return itemsTotal + deliveryFee; }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "Order: %s %nItems total: %.2f %nDelivery fee: %.2f %nFinal total: %.2f",
                orderId, itemsTotal, deliveryFee, getFinalTotal());
    }
}