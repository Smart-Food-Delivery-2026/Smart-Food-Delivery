package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.time.LocalDateTime;

class BillingServiceTest {

    private BillingService billingService;
    private Order order;

    @BeforeEach
    void setUp() {
        billingService = new BillingService(new DistanceBasedDeliveryFee(5.0, 1.0));
        order = new StandardOrder ("ORD-1", new Restaurant("Rest1", true), "Rafidia");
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

    @Test
    void normalPricing_ShouldNotChangeBill() {
        BillingService service = new BillingService(new DistanceBasedDeliveryFee(5.0, 1.0), new NormalPricing());
        Bill bill = service.createBill(order);
        assertEquals(0.0, bill.getDiscount(), 0.001);
        assertEquals(40.0, bill.getFinalTotal(), 0.001);
    }

    @Test
    void expressOrder_ShouldAutomaticallyAddExtraFee() {

        Order expressOrder = new ExpressOrder(
                "ORD-2",
                new Restaurant("Rest1", true),
                "Rafidia"
        );

        expressOrder.addItem(
                new OrderItem(new MenuItem("Pizza", 10.0, true), 3)
        );

        expressOrder.setDeliveryDistanceKm(5);

        BillingService service = new BillingService(
                new DistanceBasedDeliveryFee(5.0, 1.0),
                new NormalPricing()
        );

        assertEquals(13.0, service.calculateDeliveryFee(expressOrder), 0.001);

        assertEquals(43.0, service.createBill(expressOrder).getFinalTotal(), 0.001);
    }

    @Test
    void promotionalPricing_ShouldApplyTenPercentDiscount() {
        BillingService service = new BillingService(new DistanceBasedDeliveryFee(5.0, 1.0), new PromotionalPricing());
        Bill bill = service.createBill(order);
        assertEquals(3.0, bill.getDiscount(), 0.001);
        assertEquals(37.0, bill.getFinalTotal(), 0.001);
    }

    @Test
    void peakHourPricing_ShouldMultiplyDeliveryFee() {
        TimeProvider peakTime = mock(TimeProvider.class);
        when(peakTime.now()).thenReturn(LocalDateTime.of(2026, 5, 1, 13, 0));
        BillingService service = new BillingService(new DistanceBasedDeliveryFee(5.0, 1.0), new PeakHourPricing(peakTime));
        assertEquals(15.0, service.calculateDeliveryFee(order), 0.001);
        assertEquals(45.0, service.createBill(order).getFinalTotal(), 0.001);

    }

    @Test
    void discountBiggerThanItems_ShouldBeCapped() {
        PricingStrategy greedy = new PricingStrategy() {
            public double adjustDeliveryFee(double fee) { return fee; }
            public double calculateDiscount(double total) { return 999.0; }
        };
        BillingService service = new BillingService(new DistanceBasedDeliveryFee(5.0, 1.0), greedy);
        Bill bill = service.createBill(order);
        assertEquals(30.0, bill.getDiscount(), 0.001);
        assertEquals(10.0, bill.getFinalTotal(), 0.001);
    }

    @Test
    void nullPricingStrategy_ShouldThrow() {
        DistanceBasedDeliveryFee deliveryFee =
                new DistanceBasedDeliveryFee(5.0, 1.0);

        assertThrows(IllegalArgumentException.class,
                () -> new BillingService(deliveryFee, null));
    }


    @Test
    void expressOrderDuringPeakHour_ShouldApplyBothFees() {

        Order expressOrder = new ExpressOrder(
                "ORD-3",
                new Restaurant("Rest1", true),
                "Rafidia"
        );

        expressOrder.addItem(
                new OrderItem(new MenuItem("Pizza", 10.0, true), 3)
        );

        expressOrder.setDeliveryDistanceKm(5);

        TimeProvider peakTime = mock(TimeProvider.class);

        when(peakTime.now()).thenReturn(
                LocalDateTime.of(2026, 5, 1, 13, 0)
        );

        BillingService service = new BillingService(
                new DistanceBasedDeliveryFee(5.0, 1.0),
                new PeakHourPricing(peakTime)
        );

        assertEquals(18.0, service.calculateDeliveryFee(expressOrder), 0.001);

        assertEquals(48.0, service.createBill(expressOrder).getFinalTotal(), 0.001);
    }


    @Test
    void standardAndExpressOrders_ShouldHaveDifferentDeliveryFees() {

        Order standardOrder = new StandardOrder(
                "ORD-1",
                new Restaurant("Rest1", true),
                "Rafidia"
        );

        Order expressOrder = new ExpressOrder(
                "ORD-2",
                new Restaurant("Rest1", true),
                "Rafidia"
        );

        standardOrder.setDeliveryDistanceKm(5);
        expressOrder.setDeliveryDistanceKm(5);

        BillingService service = new BillingService(
                new DistanceBasedDeliveryFee(5.0, 1.0)
        );

        assertEquals(10.0, service.calculateDeliveryFee(standardOrder), 0.001);
        assertEquals(13.0, service.calculateDeliveryFee(expressOrder), 0.001);
    }
}