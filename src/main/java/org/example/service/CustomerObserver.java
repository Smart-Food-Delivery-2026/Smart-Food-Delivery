package org.example.service;

import org.example.Entities.Order;
import org.example.Entities.OrderObserver;

public class CustomerObserver implements OrderObserver {
    private NotificationService notificationService;

    private String customerEmail;

    public CustomerObserver(
            String customerEmail,

            NotificationService notificationService) {

        this.customerEmail = customerEmail;
        this.notificationService = notificationService;
    }

    @Override
    public void update(Order order, String event) {
        notificationService.sendNotification(
                customerEmail,
                event
        );

    }



}
