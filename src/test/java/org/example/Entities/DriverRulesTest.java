package org.example.Entities;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DriverRulesTest {

    private final Driver generic = new Driver("D1", "Ali", 1.0, 4.0);
    private final Driver bicycle = new BicycleDriver("B1", "Ali", 1.0, 4.0);
    private final Driver motorcycle = new MotorcycleDriver("M1", "Ali", 1.0, 4.0);
    private final Driver car = new CarDriver("C1", "Ali", 1.0, 4.0);

    private Order orderWith(double distanceKm, int quantity) {
        Order order = new StandardOrder("ORD-1", new Restaurant("Rest1", true), "Rafidia");
        order.addItem(new OrderItem(new MenuItem("Pizza", 10.0, true), quantity));
        order.setDeliveryDistanceKm(distanceKm);
        return order;
    }

    @Test
    void nullOrder() {
        List<Driver> drivers = Arrays.asList(generic, bicycle, motorcycle, car,new ElectricVehicleDriver("E1", "Ali", 1.0, 4.0, 40.0));
        for (Driver driver : drivers) {
            assertFalse(driver.canDeliver(null));
        }
    }

    @Test
    void bicycleOrder() {
        assertTrue(bicycle.canDeliver(orderWith(2.0, 3)));
        assertFalse(bicycle.canDeliver(orderWith(4.0, 3)));
        assertFalse(bicycle.canDeliver(orderWith(2.0, 10)));
    }

    @Test
    void motorcycleOrder() {
        assertTrue(motorcycle.canDeliver(orderWith(10.0, 10)));
        assertFalse(motorcycle.canDeliver(orderWith(12.0, 9)));
        assertFalse(motorcycle.canDeliver(orderWith(1.0, 20)));
    }

    @Test
    void carOrder() {
        assertTrue(car.canDeliver(orderWith(50.0, 30)));
        assertFalse(car.canDeliver(orderWith(5.0, 40)));
    }

    @Test
    void electricVehicleOrder() {
        Driver enough = new ElectricVehicleDriver("E1", "Omar", 2.0, 4.0, 40.0);
        Driver exact = new ElectricVehicleDriver("E2", "Hala", 2.0, 4.0, 12.0);
        Driver notEnough = new ElectricVehicleDriver("E3", "Hadi", 2.0, 4.0, 11.9);
        Order order = orderWith(10.0, 5);

        assertTrue(enough.canDeliver(order));
        assertTrue(exact.canDeliver(order));
        assertFalse(notEnough.canDeliver(order));
    }

    @Test
    void electricVehicle_ShouldRejectTooManyItems() {
        Driver electric = new ElectricVehicleDriver("E1", "Omar", 1.0, 4.0, 100.0);
        assertTrue(electric.canDeliver(orderWith(5.0, 20)));
        assertFalse(electric.canDeliver(orderWith(5.0, 21)));
    }

    @Test
    void mediumDistance_ShouldSuitMotorcycleButNotBicycle() {
        Order order = orderWith(5.0, 3);
        assertFalse(bicycle.canDeliver(order));
        assertTrue(motorcycle.canDeliver(order));
    }

    @Test
    void largeOrder_ShouldSuitCarButNotMotorcycle() {
        Order order = orderWith(2.0, 20);
        assertFalse(motorcycle.canDeliver(order));
        assertTrue(car.canDeliver(order));
    }
}