package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class DeliveryServiceEligibilityTest {

    private DeliveryService deliveryService;

    @BeforeEach
    void setUp() {
        deliveryService = new DeliveryService(new NearestDriverStrategy(), new MockNotificationService());
    }

    private Order orderWith(double distanceKm, int quantity) {
        Order order = new StandardOrder("ORD-1", new Restaurant("Rest1", true), "Rafidia");
        order.addItem(new OrderItem(new MenuItem("Pizza", 10.0, true), quantity));
        order.setDeliveryDistanceKm(distanceKm);
        return order;
    }

    @Test
    void assignment_ShouldSkipDriversThatCannotDeliver() {
        Order order = orderWith(8.0, 3);
        Driver bicycle = new BicycleDriver("B1", "Ali", 0.5, 4.0);
        Driver car = new CarDriver("C1", "Nour", 2.0, 4.0);
        boolean result = deliveryService.assignDriverToOrder(order, Arrays.asList(bicycle, car));

        assertTrue(result);
        assertSame(car, order.getAssignedDriver());
        assertEquals(DriverStatus.AVAILABLE, bicycle.getStatus());
        assertEquals(DriverStatus.BUSY, car.getStatus());
    }

    @Test
    void assignment_ShouldFailWhenNoDriverIsEligible() {
        Order order = orderWith(8.0, 3);
        Driver bicycle = new BicycleDriver("B1", "Ali", 0.5, 4.0);
        boolean result = deliveryService.assignDriverToOrder(order, Arrays.asList(bicycle));

        assertFalse(result);
        assertNull(order.getAssignedDriver());
        assertEquals(DriverStatus.AVAILABLE, bicycle.getStatus());
    }

    @Test
    void assignment_ShouldIgnoreBusyDriversEvenIfEligible() {
        Order order = orderWith(2.0, 3);
        Driver busyCar = new CarDriver("C1", "Nour", 0.5, 4.0);
        busyCar.setStatus(DriverStatus.BUSY);
        Driver freeCar = new CarDriver("C2", "Ali", 3.0, 4.0);
        boolean result = deliveryService.assignDriverToOrder(order, Arrays.asList(busyCar, freeCar));

        assertTrue(result);
        assertSame(freeCar, order.getAssignedDriver());
    }

    @Test
    void lowBatteryElectricDriver_ShouldNotBeAssigned() {
        Order order = orderWith(10.0, 3);
        Driver electric = new ElectricVehicleDriver("E1", "Rami", 1.0, 4.0, 5.0);

        assertFalse(deliveryService.assignDriverToOrder(order, Arrays.asList(electric)));
        assertNull(order.getAssignedDriver());
    }
}