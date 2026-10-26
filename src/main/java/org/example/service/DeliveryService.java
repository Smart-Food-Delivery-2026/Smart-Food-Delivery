package org.example.service;

import org.example.Entities.Driver;
import org.example.Entities.DriverStatus;
import org.example.Entities.Order;
import org.example.Entities.OrderStatus;

import java.util.ArrayList;
import java.util.List;

public class DeliveryService {

    private DriverSelectionStrategy selectionStrategy;
    private NotificationService notificationService;

    public DeliveryService(DriverSelectionStrategy selectionStrategy, NotificationService notificationService) {
        this.selectionStrategy = selectionStrategy;
        this.notificationService = notificationService;
    }

    public void setSelectionStrategy(DriverSelectionStrategy selectionStrategy) {
        this.selectionStrategy = selectionStrategy;
    }

    public boolean assignDriverToOrder(Order order, List<Driver> allDrivers) {
        List<Driver> availableDrivers = new ArrayList<>();
        for (Driver driver : allDrivers) {
            if (driver.getStatus() == DriverStatus.AVAILABLE) {
                availableDrivers.add(driver);
            }
        }

        if (availableDrivers.isEmpty()) {
            return false;
        }

        Driver selectedDriver = selectionStrategy.selectDriver(availableDrivers);

        if (selectedDriver == null) {
            return false;
        }
        order.setAssignedDriver(selectedDriver);
        selectedDriver.setStatus(DriverStatus.BUSY);


        if (notificationService != null) {
            notificationService.sendNotification("Order#" + order.getOrderId(), "Driver " + selectedDriver.getName() + " has been assigned.");
        }

        return true;
    }

    public void updateOrderStatus(Order order, OrderStatus newStatus) {
        order.changeStatus(newStatus);

        if (notificationService != null) {
            notificationService.sendNotification("Order#" + order.getOrderId(), "Order status changed to: " + newStatus);
        }
    }
}