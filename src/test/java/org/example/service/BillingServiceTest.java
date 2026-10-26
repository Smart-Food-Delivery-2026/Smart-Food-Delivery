package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BillingServiceTest {

    private BillingService billingService;
    private Order order;

    @BeforeEach
    void setUp() {
        billingService = new BillingService(new DistanceBasedDeliveryFee(5.0, 1.0));
        order = new Order("ORD-1", new Restaurant("Rest1", true), "Rafidia");
        order.addItem(new OrderItem(new MenuItem("Pizza", 10.0, true), 3));
        order.setDeliveryDistanceKm(5);
    }

    @Test
    void deliveryFee_ShouldBeBasedOnDistance() {
        assertEquals(10.0, billingService.calculateDeliveryFee(order), 0.001);
    }

    @Test
    void longerDistance_ShouldCostMore() {
        double near = billingService.calculateDeliveryFee(order);
        order.setDeliveryDistanceKm(10);
        double far = billingService.calculateDeliveryFee(order);
        assertTrue(far > near);
    }

    @Test
    void bill_ShouldIncludeDeliveryFeeInFinalTotal() {
        Bill bill = billingService.createBill(order);

        assertEquals(30.0, bill.getItemsTotal(), 0.001);
        assertEquals(10.0, bill.getDeliveryFee(), 0.001);
        assertEquals(40.0, bill.getFinalTotal(), 0.001);
    }

    @Test
    void bill_ShouldDisplayFeeAndTotal() {
        String text = billingService.createBill(order).toString();

        assertTrue(text.contains("Delivery fee: 10.00"));
        assertTrue(text.contains("Final total: 40.00"));
    }

    @Test
    void nullOrder_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> billingService.createBill(null));
    }

    @Test
    void nullStrategy_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new BillingService(null));
    }

    @Test
    void itemsTotal_ShouldNotChangeBecauseOfFee() {
        billingService.createBill(order);
        assertEquals(30.0, order.calculateTotal(), 0.001);
    }
}