package org.example.service;

import org.example.Entities.OrderType;
import java.time.LocalDateTime;
import java.util.List;

public class DeliveryDetails {

    private final String deliveryAddress;
    private final List<String> validDeliveryZones;
    private final OrderType orderType;
    private final LocalDateTime scheduledDeliveryTime;

    public DeliveryDetails(String deliveryAddress,
                           List<String> validDeliveryZones,
                           OrderType orderType,
                           LocalDateTime scheduledDeliveryTime) {
        this.deliveryAddress = deliveryAddress;
        this.validDeliveryZones = validDeliveryZones;
        this.orderType = orderType;
        this.scheduledDeliveryTime = scheduledDeliveryTime;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public List<String> getValidDeliveryZones() {
        return validDeliveryZones;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public LocalDateTime getScheduledDeliveryTime() {
        return scheduledDeliveryTime;
    }
}
