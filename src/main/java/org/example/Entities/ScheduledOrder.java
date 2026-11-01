package org.example.Entities;

import java.time.LocalDateTime;

public class ScheduledOrder extends Order {
    private LocalDateTime scheduledDeliveryTime;

    public ScheduledOrder(String orderId, Restaurant restaurant, String deliveryAddress,
                          LocalDateTime scheduledDeliveryTime) {

        super(orderId, restaurant, deliveryAddress);

        if (scheduledDeliveryTime == null || !scheduledDeliveryTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Scheduled delivery time must be in the future"
            );
        }

        this.scheduledDeliveryTime = scheduledDeliveryTime;
    }

    public LocalDateTime getScheduledDeliveryTime() {
        return scheduledDeliveryTime;
    }
}
