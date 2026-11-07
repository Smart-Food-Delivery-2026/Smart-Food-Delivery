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

        validZones = Arrays.asList("Nablus - Rafidia", "Nablus - City Center");
    }

    @Test
    void testPlaceOrder_Success_ShouldCreatePendingOrderWithCorrectTotal() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));
        String address = "Nablus - Rafidia";
        double minOrderValue = 15.0;


        Order order = orderService.placeOrder(
                "ORD-001", restaurant, items, address, minOrderValue, validZones,
                OrderType.STANDARD, null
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

        assertThrows(IllegalArgumentException.class, () -> {
            orderService.placeOrder("ORD-002", restaurant, emptyItems, address, 10.0, validZones ,OrderType.STANDARD, null);
        });
    }

    @Test
    void testPlaceOrder_UnavailableItem_ShouldThrowException() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(unavailableItem, 1));
        String address = "Nablus - Rafidia";

        assertThrows(IllegalArgumentException.class, () -> {
            orderService.placeOrder("ORD-003", restaurant, items, address, 5.0, validZones,OrderType.STANDARD, null);
        });
    }



    @Test
    void testPlaceOrder_BelowMinimumValue_ShouldThrowException() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 1));
        String address = "Nablus - Rafidia";
        double minOrderValue = 25.0;

        assertThrows(IllegalArgumentException.class, () -> {
            orderService.placeOrder("ORD-004", restaurant, items, address, minOrderValue, validZones,OrderType.STANDARD, null);
        });
    }

    @Test
    void testPlaceOrder_InvalidDeliveryZone_ShouldThrowException() {
        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));
        String invalidAddress = "Outside Zone Area";

        assertThrows(IllegalArgumentException.class, () -> {
            orderService.placeOrder("ORD-005", restaurant, items, invalidAddress, 10.0, validZones,OrderType.STANDARD, null);
        });
    }
    @Test
    void testCancelOrder_PendingOrder_ShouldSucceed() {
        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));
        Order order = orderService.placeOrder("ORD-006", restaurant, items, "Nablus - Rafidia", 10.0, validZones,OrderType.STANDARD, null);

        boolean isCancelled = orderService.cancelOrder(order);

        assertTrue(isCancelled);
        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }


    @Test
    void testCancelOrder_PreparingOrder_ShouldFail() {
        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));
        Order order = orderService.placeOrder("ORD-007", restaurant, items, "Nablus - Rafidia", 10.0, validZones,OrderType.STANDARD, null);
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

        Order order = orderService.placeOrder(
                "ORD-008",
                restaurant,
                items,
                "Nablus - Rafidia",
                10.0,
                validZones,
                OrderType.EXPRESS,
                null
        );

        assertNotNull(order);
        assertTrue(order instanceof ExpressOrder);
    }

    @Test
    void testPlaceOrder_Scheduled_ShouldCreateScheduledOrder() {

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));

        LocalDateTime deliveryTime = LocalDateTime.now().plusDays(1);

        Order order = orderService.placeOrder(
                "ORD-009",
                restaurant,
                items,
                "Nablus - Rafidia",
                10.0,
                validZones,
                OrderType.SCHEDULED,
                deliveryTime
        );

        assertNotNull(order);
        assertTrue(order instanceof ScheduledOrder);

        ScheduledOrder scheduledOrder = (ScheduledOrder) order;

        assertEquals(deliveryTime, scheduledOrder.getScheduledDeliveryTime());

    }



    @Test
    void testPlaceOrder_ShouldNotifyCustomerUsingMockito() {

        NotificationService notification = mock(NotificationService.class);

        OrderService service = new OrderService(notification);

        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem(validItem, 2));

        Order order = service.placeOrder(
                "ORD-010",
                restaurant,
                items,
                "Nablus - Rafidia",
                15.0,
                validZones,
                OrderType.STANDARD,
                null,
                "customer@email.com"
        );

        assertNotNull(order);

        verify(notification).sendNotification(
                eq("customer@email.com"),
                contains("Order placed")
        );
    }
}