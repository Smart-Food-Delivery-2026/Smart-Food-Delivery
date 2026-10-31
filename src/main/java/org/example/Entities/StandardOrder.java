package org.example.Entities;

public class StandardOrder extends Order{
    public StandardOrder(
            String orderId, Restaurant restaurant,  String deliveryAddress) {
        super(orderId, restaurant, deliveryAddress);
    }
}
