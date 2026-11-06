package org.example.Entities;

import java.util.ArrayList;
import java.util.List;

public abstract class Order {

    private String orderId;
    private Restaurant restaurant;
    private List<OrderItem> items;
    private OrderStatus status;
    private String deliveryAddress;
    private Driver assignedDriver;
    private double deliveryDistanceKm;

    private List<OrderObserver> observers = new ArrayList<>();
    public Order(String orderId, Restaurant restaurant, String deliveryAddress) {
        this.orderId = orderId;
        this.restaurant = restaurant;
        this.deliveryAddress = deliveryAddress;
        this.items = new ArrayList<>();
        this.status = OrderStatus.PENDING;
    }

    public void addItem(OrderItem item) {
        ensureModifiable();
        items.add(item);
    }

    public String getOrderId() {
        return orderId;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    /*change this to changeStatus
    public void setStatus(OrderStatus status) {
        this.status = status;
    }*/
    public void changeStatus(OrderStatus newStatus) {
        if (!status.canTransitionTo(newStatus)) {
            throw new IllegalStateException("Invalid transition:"+status+" -> "+newStatus);
        }
        OrderStatus oldStatus = status;
        this.status = newStatus;

        notifyObservers(
                "Order status changed from " + oldStatus + " to " + newStatus
        );
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public double getDeliveryDistanceKm() { return deliveryDistanceKm; }

    public void setDeliveryDistanceKm(double deliveryDistanceKm) {
        ensureModifiable();
        if (deliveryDistanceKm < 0) {
            throw new IllegalArgumentException("Delivery distance can not be negative.");
        }
        this.deliveryDistanceKm = deliveryDistanceKm;
    }

    public double calculateTotal() {
        double total = 0.0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public Driver getAssignedDriver() { return assignedDriver; }
    public void setAssignedDriver(Driver assignedDriver) {
        ensureModifiable();
        this.assignedDriver = assignedDriver;

        if (assignedDriver != null)
        {
            notifyObservers(
                    "Driver " + assignedDriver.getName() + " has been assigned."
            );

        }
    }


    public void notifyOrderPlaced() {
        notifyObservers("Order placed.");
    }

    private void ensureModifiable() {
        if (status == OrderStatus.DELIVERED || status == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Delivered or cancelled orders cannot be modified");
        }
    }




    public void addObserver(OrderObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String event) {
        for (OrderObserver observer : observers) {
            observer.update(this, event);
        }
    }


}
