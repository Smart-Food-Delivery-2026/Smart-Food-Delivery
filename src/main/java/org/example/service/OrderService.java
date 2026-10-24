package org.example.service;

import org.example.Entities.Order;
import org.example.Entities.OrderItem;
import org.example.Entities.OrderStatus;
import org.example.Entities.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private List<Order> orders = new ArrayList<>();


    public Order placeOrder(String orderId, Restaurant restaurant, List<OrderItem> items,
                            String deliveryAddress, double minOrderValue, List<String> validDeliveryZones) {


        if (restaurant == null || items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain a valid restaurant and at least one item.");
        }


        if (deliveryAddress == null || deliveryAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid delivery address.");
        }


        if (validDeliveryZones != null && !validDeliveryZones.contains(deliveryAddress)) {
            throw new IllegalArgumentException("Delivery address is outside the restaurant's delivery zone.");
        }


        for (OrderItem item : items) {
            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Invalid item quantity.");
            }
            if (item.getMenuItem() == null || !item.getMenuItem().isAvailable()) {
                throw new IllegalArgumentException("Order contains unavailable items.");
            }
        }


        Order newOrder = new Order(orderId, restaurant, deliveryAddress);
        for (OrderItem item : items) {
            newOrder.addItem(item);
        }


        if (newOrder.calculateTotal() < minOrderValue) {
            throw new IllegalArgumentException("Order total is below the minimum order value.");
        }


        newOrder.setStatus(OrderStatus.PENDING);
        orders.add(newOrder);

        return newOrder;
    }


    public boolean cancelOrder(Order order) {
        if (order == null) {
            return false;
        }


        if (order.getStatus() == OrderStatus.PENDING) {
            order.setStatus(OrderStatus.CANCELLED);
            return true;
        }


        return false;
    }

    public List<Order> getOrders() {
        return orders;
    }
}
