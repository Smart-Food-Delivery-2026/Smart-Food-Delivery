package org.example.service;

import org.example.Entities.Order;
import org.example.Entities.OrderItem;
import org.example.Entities.OrderStatus;
import org.example.Entities.Restaurant;

import java.util.ArrayList;
import java.util.List;

import org.example.Entities.OrderType;
import org.example.Entities.StandardOrder;
import org.example.Entities.ExpressOrder;
import org.example.Entities.ScheduledOrder;

import java.time.LocalDateTime;

public class OrderService {

    private List<Order> orders = new ArrayList<>();

    private NotificationService notificationService;

    public OrderService() {
        this.notificationService = null;
    }

    public OrderService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }



    public Order placeOrder(String orderId,
                            Restaurant restaurant,
                            List<OrderItem> items,
                            double minOrderValue,
                            DeliveryDetails details) {

        return placeOrder(orderId, restaurant, items,
                minOrderValue, details, null);
    }

    public Order placeOrder(String orderId,
                            Restaurant restaurant,
                            List<OrderItem> items,
                            double minOrderValue,
                            DeliveryDetails details,
                            String customerEmail) {

        String deliveryAddress = details.getDeliveryAddress();
        List<String> validDeliveryZones = details.getValidDeliveryZones();
        OrderType orderType = details.getOrderType();
        LocalDateTime scheduledDeliveryTime = details.getScheduledDeliveryTime();


        if (restaurant == null || items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain a valid restaurant and at least one item.");
        }


        if (deliveryAddress == null || deliveryAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid delivery address.");
        }


        if (validDeliveryZones != null && !validDeliveryZones.contains(deliveryAddress)) {
            throw new IllegalArgumentException("Delivery address is outside the restaurant's delivery zone.");
        }


        validateOrderItems(items);


        if (orderType == null) {
            throw new IllegalArgumentException("Order type cannot be null.");
        }

        Order newOrder;

        switch (orderType) {

            case STANDARD:
                newOrder = new StandardOrder(
                        orderId, restaurant, deliveryAddress);
                break;

            case EXPRESS:
                newOrder = new ExpressOrder(
                        orderId, restaurant, deliveryAddress);
                break;

            case SCHEDULED:
                newOrder = new ScheduledOrder(
                        orderId, restaurant, deliveryAddress,
                        scheduledDeliveryTime);
                break;

            default:
                throw new IllegalArgumentException("Invalid order type.");
        }


        for (OrderItem item : items) {
            newOrder.addItem(item);
        }


        if (newOrder.calculateTotal() < minOrderValue) {
            throw new IllegalArgumentException("Order total is below the minimum order value.");
        }



        orders.add(newOrder);

        if (notificationService != null &&
                customerEmail != null &&
                !customerEmail.trim().isEmpty()) {

            newOrder.addObserver(
                    new CustomerObserver(customerEmail, notificationService)
            );

            newOrder.notifyOrderPlaced();
        }

        return newOrder;
    }


    public boolean cancelOrder(Order order) {
        if (order == null) {
            return false;
        }


        if (order.getStatus() == OrderStatus.PENDING) {
            order.changeStatus(OrderStatus.CANCELLED);
            return true;
        }


        return false;
    }


    private void validateOrderItems(List<OrderItem> items) {
        for (OrderItem item : items) {
            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Invalid item quantity.");
            }

            if (item.getMenuItem() == null || !item.getMenuItem().isAvailable()) {
                throw new IllegalArgumentException("Order contains unavailable items.");
            }
        }
    }


    public List<Order> getOrders() {
        return orders;
    }
}
