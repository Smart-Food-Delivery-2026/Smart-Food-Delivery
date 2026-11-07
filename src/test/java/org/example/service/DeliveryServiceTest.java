package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DeliveryServiceTest {

    private DeliveryService deliveryService;
    private MockNotificationService mockNotificationService;
    private Order order;
    private List<Driver> drivers;

    private List<Driver> mixedDrivers() {
        List<Driver> list = new ArrayList<>();
        list.add(new BicycleDriver("B1", "Ali", 3.0, 4.0));
        list.add(new CarDriver("C1", "Nour", 5.0, 4.0));
        return list;
    }

    @BeforeEach
    public void setUp() {
        mockNotificationService = new MockNotificationService();
        DriverSelectionStrategy nearestStrategy = new NearestDriverStrategy();
        deliveryService = new DeliveryService(nearestStrategy, mockNotificationService);

        Restaurant restaurant = new Restaurant("Rest1", true);
        order = new StandardOrder("ORD-001", restaurant, "Rafidia");

        order.addObserver(
                new CustomerObserver("customer@test.com", mockNotificationService)
        );
        drivers = new ArrayList<>();
        drivers.add(new Driver("D1", "Ahmad", 2.5, 4.5));
        drivers.add(new Driver("D2", "Mohammad", 1.0, 4.8));
    }

    @Test
      public void testAssignDriverSuccess() {
        boolean result = deliveryService.assignDriverToOrder(order, drivers);

        assertTrue(result);
        assertNotNull(order.getAssignedDriver());
        assertEquals("D2", order.getAssignedDriver().getId());
        assertEquals(DriverStatus.BUSY, order.getAssignedDriver().getStatus());
        assertTrue(mockNotificationService.wasMessageSent("Driver"));
    }

    @Test
    public void testAssignDriverNoAvailableDrivers() {
        for (Driver d : drivers) {
            d.setStatus(DriverStatus.BUSY);
        }

        boolean result = deliveryService.assignDriverToOrder(order, drivers);

        assertFalse(result);
        assertNull(order.getAssignedDriver());
    }
    @Test
    public void testAssignDriverToCancelledOrder_ShouldThrowAndKeepDriverAvailable() {
        order.changeStatus(OrderStatus.CANCELLED);
        assertThrows(IllegalStateException.class,() -> deliveryService.assignDriverToOrder(order, drivers));

        for (Driver d : drivers) {
            assertEquals(DriverStatus.AVAILABLE, d.getStatus());
        }
    }

    @Test
    public void testUpdateOrderStatus() {
        deliveryService.updateOrderStatus(order, OrderStatus.CONFIRMED);

        assertEquals(OrderStatus.CONFIRMED, order.getStatus());
        assertTrue(mockNotificationService.wasMessageSent("Order status changed"));
    }

    @Test
    public void testFastestDriverStrategy() {
        deliveryService.setSelectionStrategy(new FastestDriverStrategy());

        boolean result = deliveryService.assignDriverToOrder(order, mixedDrivers());

        assertTrue(result);
        assertEquals("C1", order.getAssignedDriver().getId());
    }

    @Test
    public void testCorrectStrategyIsApplied() {
        Order nearestOrder = new StandardOrder("ORD-A", new Restaurant("Rest1", true), "Rafidia");
        Order fastestOrder = new StandardOrder("ORD-B", new Restaurant("Rest1", true), "Rafidia");

        deliveryService.setSelectionStrategy(new NearestDriverStrategy());
        deliveryService.assignDriverToOrder(nearestOrder, mixedDrivers());

        deliveryService.setSelectionStrategy(new FastestDriverStrategy());
        deliveryService.assignDriverToOrder(fastestOrder, mixedDrivers());

        assertEquals("B1", nearestOrder.getAssignedDriver().getId());
        assertEquals("C1", fastestOrder.getAssignedDriver().getId());
    }

    @Test
    public void testAssignDriverWithEmptyDriverList() {
        assertFalse(deliveryService.assignDriverToOrder(order, new ArrayList<>()));
        assertNull(order.getAssignedDriver());
    }
}