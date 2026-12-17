package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

class OrderEmailNotificationTest {

    @Test
    void customerShouldReceiveEmailWhenOrderIsPlaced() {



        NotificationService mockNotificationService =
                mock(NotificationService.class);

        OrderService orderService =
                new OrderService(mockNotificationService);

        Restaurant restaurant =
                new Restaurant("Test Restaurant", true);

        MenuItem menuItem =
                new MenuItem("Burger", 10.0, true);

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(menuItem, 2));

        List<String> validZones = new ArrayList<>();
        validZones.add("Nablus - Rafidia");

        String customerEmail = "customer@gmail.com";




        DeliveryDetails details = new DeliveryDetails(
                "Nablus - Rafidia",
                validZones,
                OrderType.STANDARD,
                null
        );

        orderService.placeOrder(
                "TEST-001",
                restaurant,
                items,
                10.0,
                details,
                customerEmail
        );

        verify(mockNotificationService, times(1))
                .sendNotification(
                        eq(customerEmail),
                        eq("Order placed.")
                );
    }
}