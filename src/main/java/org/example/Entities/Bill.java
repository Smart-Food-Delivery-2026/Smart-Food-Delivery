package org.example.Entities;

import java.util.Locale;

public class Bill {

    private final String orderId;
    private final double itemsTotal;
    private final double deliveryFee;
    private final double discount;


    public Bill(String orderId, double itemsTotal, double deliveryFee) {
        this.orderId = orderId;
        this.itemsTotal = itemsTotal;
        this.deliveryFee = deliveryFee;
        this.discount=0.0;
    }
    public Bill(String orderId, double itemsTotal, double discount, double deliveryFee) {
        if (discount < 0 || discount > itemsTotal) {throw new IllegalArgumentException("Discount must be between 0 and items total."); }
        this.orderId = orderId;
        this.itemsTotal = itemsTotal;
        this.discount = discount;
        this.deliveryFee = deliveryFee;
    }

    public String getOrderId() { return orderId; }

    public double getItemsTotal() { return itemsTotal; }

    public double getDeliveryFee() { return deliveryFee; }

    public double getFinalTotal() { return itemsTotal- discount + deliveryFee; }

    public double getDiscount() { return discount; }

    @Override
    public String toString() {
        return String.format(Locale.US,
                "Order: %s %nItems total: %.2f %nDiscount: %.2f %nDelivery fee: %.2f %nFinal total: %.2f",
                orderId, itemsTotal, discount, deliveryFee, getFinalTotal());
    }
}