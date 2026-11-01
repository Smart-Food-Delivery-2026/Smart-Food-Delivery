package org.example.Entities;

public class ExpressOrder extends Order{
    public ExpressOrder (
            String orderId, Restaurant restaurant,  String deliveryAddress) {
        super(orderId, restaurant, deliveryAddress);
    }
}
