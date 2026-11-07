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

        for (Driver driver : allDrivers ) {
            if (driver.getStatus() == DriverStatus.AVAILABLE && driver.canDeliver(order)) {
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

        return true;
    }

    public void updateOrderStatus(Order order, OrderStatus newStatus) {
        order.changeStatus(newStatus);
    }
}