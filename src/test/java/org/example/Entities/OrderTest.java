package org.example.Entities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    private Order order;

    @BeforeEach
    void setUp() {
        order = new StandardOrder("ORD-1", new Restaurant("Rest1", true), "Rafidia");
    }

    private void moveToDelivered(Order o) {
        o.changeStatus(OrderStatus.CONFIRMED);
        o.changeStatus(OrderStatus.PREPARING);
        o.changeStatus(OrderStatus.READY);
        o.changeStatus(OrderStatus.OUT_FOR_DELIVERY);
        o.changeStatus(OrderStatus.DELIVERED);
    }

    @Test
    void newOrder_ShouldStartPending() {
        assertEquals(OrderStatus.PENDING, order.getStatus());
    }

    @Test
    void fullLifecycle_ShouldReachDelivered() {
        moveToDelivered(order);
        assertEquals(OrderStatus.DELIVERED, order.getStatus());
    }

    @Test
    void invalidTransition_ShouldThrowAndKeepStatus() {
        assertThrows(IllegalStateException.class,
                () -> order.changeStatus(OrderStatus.PREPARING));
        assertEquals(OrderStatus.PENDING, order.getStatus());
    }

    @Test
    void nullStatus_ShouldThrow() {
        assertThrows(IllegalStateException.class, () -> order.changeStatus(null));
    }

    @Test
    void deliveredOrder_ShouldNotChangeStatus() {
        moveToDelivered(order);
        assertThrows(IllegalStateException.class,
                () -> order.changeStatus(OrderStatus.CANCELLED));
    }

    @Test
    void deliveredOrder_ShouldNotAcceptNewItems() {
        moveToDelivered(order);
        OrderItem item = new OrderItem(new MenuItem("Pizza", 10.0, true), 1);
        assertThrows(IllegalStateException.class, () -> order.addItem(item));
    }

    @Test
    void deliveredOrder_ShouldNotChangeDriver() {
        moveToDelivered(order);
        Driver driver = new Driver("D1", "Ahmad", 1.0, 4.5);
        assertThrows(IllegalStateException.class, () -> order.setAssignedDriver(driver));
    }

    @Test
    void cancelledOrder_ShouldNotAcceptNewItems() {
        order.changeStatus(OrderStatus.CANCELLED);
        OrderItem item = new OrderItem(new MenuItem("Pizza", 10.0, true), 1);
        assertThrows(IllegalStateException.class, () -> order.addItem(item));
    }

    @Test
    void newOrder_ShouldHaveZeroDistance() {
        assertEquals(0.0, order.getDeliveryDistanceKm(), 0.001);
    }

    @Test
    void setDeliveryDistance_ShouldStoreValue() {
        order.setDeliveryDistanceKm(4.5);
        assertEquals(4.5, order.getDeliveryDistanceKm(), 0.001);
    }

    @Test
    void negativeDistance_ShouldThrowAndKeepOldValue() {
        order.setDeliveryDistanceKm(3.0);
        assertThrows(IllegalArgumentException.class, () -> order.setDeliveryDistanceKm(-1));
        assertEquals(3.0, order.getDeliveryDistanceKm(), 0.001);
    }

    @Test
    void deliveredOrder_ShouldNotChangeDistance() {
        moveToDelivered(order);
        assertThrows(IllegalStateException.class, () -> order.setDeliveryDistanceKm(5.0));
    }
}