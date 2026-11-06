package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

public class OrderObserverTest {

    @Test
    void observersShouldReceiveStatusUpdates() {

        MockNotificationService notification =
                new MockNotificationService();

        Restaurant restaurant = new Restaurant("Test Restaurant", true);

        Order order = new StandardOrder(
                "ORD-1", restaurant, "Nablus"
        );

        order.addObserver(
                new CustomerObserver("customer@email.com", notification)
        );

        order.addObserver(
                new RestaurantObserver(notification)
        );

        order.changeStatus(OrderStatus.CONFIRMED);

        assertTrue(notification.wasMessageSent("customer@email.com"));
        assertTrue(notification.wasMessageSent("Test Restaurant"));
        assertTrue(notification.wasMessageSent("CONFIRMED"));
    }

    @Test
    void observersShouldReceiveDriverAssignment() {

        MockNotificationService notification =
                new MockNotificationService();

        Restaurant restaurant = new Restaurant("Test Restaurant", true);

        Order order = new StandardOrder(
                "ORD-2", restaurant, "Nablus"
        );

        order.addObserver(
                new DriverObserver(notification)
        );

        Driver driver = new Driver("D1", "Ahmad", 2.0, 4.5);

        order.setAssignedDriver(driver);

        assertTrue(notification.wasMessageSent("Ahmad"));
    }

    @Test
    void removedObserverShouldNotReceiveUpdates() {

        MockNotificationService notification =
                new MockNotificationService();

        Order order = new StandardOrder(
                "ORD-3",
                new Restaurant("Test", true),
                "Nablus"
        );

        CustomerObserver observer =
                new CustomerObserver("customer@email.com", notification);

        order.addObserver(observer);
        order.removeObserver(observer);

        order.changeStatus(OrderStatus.CONFIRMED);

        assertFalse(notification.wasMessageSent("customer@email.com"));
    }


    @Test
    void customerObserverShouldUseMockito() {

        NotificationService notification = mock(NotificationService.class);

        Restaurant restaurant = new Restaurant("Test Restaurant", true);

        Order order = new StandardOrder("ORD-4", restaurant, "Nablus");

        order.addObserver(
                new CustomerObserver("customer@email.com", notification)
        );

        order.changeStatus(OrderStatus.CONFIRMED);

        verify(notification).sendNotification(
                eq("customer@email.com"),
                contains("CONFIRMED")
        );
    }


    @Test
    void driverObserverShouldUseMockito() {

        NotificationService notification = mock(NotificationService.class);

        Restaurant restaurant = new Restaurant("Test Restaurant", true);

        Order order = new StandardOrder("ORD-5", restaurant, "Nablus");

        order.addObserver(new DriverObserver(notification));

        Driver driver = new Driver("D1", "Ahmad", 2.0, 4.5);

        order.setAssignedDriver(driver);

        verify(notification).sendNotification(
                eq("Driver: Ahmad"),
                contains("Ahmad")
        );
    }

    @Test
    void removedObserverShouldNotSendNotificationUsingMockito() {

        NotificationService notification = mock(NotificationService.class);

        Order order = new StandardOrder(
                "ORD-6",
                new Restaurant("Test", true),
                "Nablus"
        );

        CustomerObserver observer =
                new CustomerObserver("customer@email.com", notification);

        order.addObserver(observer);
        order.removeObserver(observer);

        order.changeStatus(OrderStatus.CONFIRMED);

        verifyNoInteractions(notification);
    }
}
