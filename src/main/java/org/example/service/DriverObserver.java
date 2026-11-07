package org.example.service;

import org.example.Entities.Order;
import org.example.Entities.OrderObserver;

public class DriverObserver implements OrderObserver {


    private NotificationService notificationService;

    public DriverObserver(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Override
    public void update(Order order, String event) {

        if (order.getAssignedDriver() != null) {
            notificationService.sendNotification(
                    "Driver: " + order.getAssignedDriver().getName(),
                    event
            );
        }


    }



}
