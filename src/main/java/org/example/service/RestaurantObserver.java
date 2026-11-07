package org.example.service;

import org.example.Entities.Order;
import org.example.Entities.OrderObserver;

public class RestaurantObserver implements OrderObserver {

    private NotificationService notificationService;

    public RestaurantObserver(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Override
    public void update(Order order, String event) {
        notificationService.sendNotification(
                "Restaurant: " + order.getRestaurant().getName(),
                event
        );
    }


}
