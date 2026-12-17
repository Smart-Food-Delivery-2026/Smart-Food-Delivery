package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class OrderServiceTest {

    private OrderService orderService;
    private Restaurant restaurant;
    private MenuItem validItem;
    private MenuItem unavailableItem;
    private List<String> validZones;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
        restaurant = new Restaurant("Pizza Palace", true);

        validItem = new MenuItem("Margherita Pizza", 10.0, true);
        unavailableItem = new MenuItem("Seafood Pizza", 15.0, false);

        restaurant.addMenuItem(validItem);
        restaurant.addMenuItem(unavailableItem);

        validZones = Arrays.asList(
                "Nablus - Rafidia", "Nablus - City Center");
    }

    @Test
    void testPlaceOrder_Success_ShouldCreatePendingOrderWithCorrectTotal() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));
        String address = "Nablus - Rafidia";
        double minOrderValue = 15.0;

        DeliveryDetails details = new DeliveryDetails(
                address, validZones, OrderType.STANDARD, null);

        Order order = orderService.placeOrder(
                "ORD-001", restaurant, items, minOrderValue, details
        );

        assertNotNull(order);
        assertEquals("ORD-001", order.getOrderId());
        assertEquals(OrderStatus.PENDING, order.getStatus());
        assertEquals(20.0, order.calculateTotal());
    }

    @Test
    void testPlaceOrder_EmptyCart_ShouldThrowException() {

        List<OrderItem> emptyItems = new ArrayList<>();
        String address = "Nablus - Rafidia";

        DeliveryDetails details = new DeliveryDetails(
                address, validZones, OrderType.STANDARD, null);

        assertThrows(IllegalArgumentException.class, () -> {
            orderService.placeOrder(
                    "ORD-002", restaurant, emptyItems, 10.0, details);
        });
    }

    @Test
    void testPlaceOrder_UnavailableItem_ShouldThrowException() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(unavailableItem, 1));
        String address = "Nablus - Rafidia";

        DeliveryDetails details = new DeliveryDetails(
                address, validZones, OrderType.STANDARD, null);

        assertThrows(IllegalArgumentException.class, () -> {
            orderService.placeOrder(
                    "ORD-003", restaurant, items, 5.0, details);
        });
    }

    @Test
    void testPlaceOrder_BelowMinimumValue_ShouldThrowException() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 1));
        String address = "Nablus - Rafidia";
        double minOrderValue = 25.0;

        DeliveryDetails details = new DeliveryDetails(
                address, validZones, OrderType.STANDARD, null);

        assertThrows(IllegalArgumentException.class, () -> {
            orderService.placeOrder(
                    "ORD-004", restaurant, items, minOrderValue, details);
        });
    }

    @Test
    void testPlaceOrder_InvalidDeliveryZone_ShouldThrowException() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));
        String invalidAddress = "Outside Zone Area";

        DeliveryDetails details = new DeliveryDetails(
                invalidAddress, validZones, OrderType.STANDARD, null);

        assertThrows(IllegalArgumentException.class, () -> {
            orderService.placeOrder(
                    "ORD-005", restaurant, items, 10.0, details);
        });
    }

    @Test
    void testCancelOrder_PendingOrder_ShouldSucceed() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));

        DeliveryDetails details = new DeliveryDetails(
                "Nablus - Rafidia", validZones, OrderType.STANDARD, null);

        Order order = orderService.placeOrder(
                "ORD-006", restaurant, items, 10.0, details);

        boolean isCancelled = orderService.cancelOrder(order);

        assertTrue(isCancelled);
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    void testCancelOrder_PreparingOrder_ShouldFail() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));

        DeliveryDetails details = new DeliveryDetails(
                "Nablus - Rafidia", validZones, OrderType.STANDARD, null);

        Order order = orderService.placeOrder(
                "ORD-007", restaurant, items, 10.0, details);

        order.changeStatus(OrderStatus.CONFIRMED);
        order.changeStatus(OrderStatus.PREPARING);

        boolean isCancelled = orderService.cancelOrder(order);

        assertFalse(isCancelled);
        assertEquals(OrderStatus.PREPARING, order.getStatus());
    }

    @Test
    void testPlaceOrder_Express_ShouldCreateExpressOrder() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));

        DeliveryDetails details = new DeliveryDetails(
                "Nablus - Rafidia", validZones, OrderType.EXPRESS, null);

        Order order = orderService.placeOrder(
                "ORD-008", restaurant, items, 10.0, details);

        assertNotNull(order);
        assertTrue(order instanceof ExpressOrder);
    }

    @Test
    void testPlaceOrder_Scheduled_ShouldCreateScheduledOrder() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));

        LocalDateTime deliveryTime = LocalDateTime.now().plusDays(1);

        DeliveryDetails details = new DeliveryDetails(
                "Nablus - Rafidia", validZones,
                OrderType.SCHEDULED, deliveryTime);

        Order order = orderService.placeOrder(
                "ORD-009", restaurant, items, 10.0, details);

        assertNotNull(order);
        assertTrue(order instanceof ScheduledOrder);

        ScheduledOrder scheduledOrder = (ScheduledOrder) order;

        assertEquals(deliveryTime,
                scheduledOrder.getScheduledDeliveryTime());
    }

    @Test
    void testPlaceOrder_ShouldNotifyCustomerUsingMockito() {

        NotificationService notification = mock(NotificationService.class);

        OrderService service = new OrderService(notification);

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));

        DeliveryDetails details = new DeliveryDetails(
                "Nablus - Rafidia", validZones, OrderType.STANDARD, null);

        Order order = service.placeOrder(
                "ORD-010", restaurant, items, 15.0,
                details, "customer@email.com");

        assertNotNull(order);

        verify(notification).sendNotification(
                eq("customer@email.com"),
                contains("Order placed")
        );
    }
}