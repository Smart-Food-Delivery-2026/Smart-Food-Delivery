package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CheckoutServiceTest {
    private PaymentService paymentService;
    private BillingService billingService;
    private CheckoutService checkoutService;
    private Order order;

    @BeforeEach
    void setUp() {
        paymentService = mock(PaymentService.class);
        billingService = new BillingService(new DistanceBasedDeliveryFee(5.0, 1.0));
        checkoutService = new CheckoutService(billingService, paymentService);

        order = new StandardOrder("ORD-1", new Restaurant("Rest1", true), "Rafidia");
        order.addItem(new OrderItem(new MenuItem("Pizza", 10.0, true), 3));
        order.setDeliveryDistanceKm(5);
    }

    @Test
    void checkout_ShouldSendTheBillToPaymentService() {
        Payment paid = new Payment("ORD-1", 40.0, 40.0, PaymentMethod.CASH, PaymentStatus.PAID);
        when(paymentService.processPayment(any(Bill.class), eq(40.0))).thenReturn(paid);

        Payment result = checkoutService.checkout(order, 40.0);

        assertSame(paid, result);
        ArgumentCaptor<Bill> captor = ArgumentCaptor.forClass(Bill.class);
        verify(paymentService, times(1)).processPayment(captor.capture(), eq(40.0));
        assertEquals(40.0, captor.getValue().getFinalTotal(), 0.001);
    }

    @Test
    void failedPayment_ShouldBeReturnedAsIs() {
        Payment failed = new Payment("ORD-1", 40.0, 10.0, PaymentMethod.CASH, PaymentStatus.FAILED);
        when(paymentService.processPayment(any(Bill.class), eq(10.0))).thenReturn(failed);

        assertEquals(PaymentStatus.FAILED, checkoutService.checkout(order, 10.0).getStatus());
    }

    @Test
    void nullOrder_ShouldThrowWithoutCallingPaymentService() {
        assertThrows(IllegalArgumentException.class, () -> checkoutService.checkout(null, 40.0));
        verifyNoInteractions(paymentService);
    }

    @Test
    void nullDependencies_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new CheckoutService(null, paymentService));
        assertThrows(IllegalArgumentException.class, () -> new CheckoutService(billingService, null));
    }

    @Test
    void checkoutWithCashService_ShouldRecordThePayment() {
        CashPaymentService cash = new CashPaymentService();
        CheckoutService real = new CheckoutService(billingService, cash);

        Payment payment = real.checkout(order, 50.0);

        assertEquals(PaymentStatus.PAID, payment.getStatus());
        assertEquals(10.0, payment.getChange(), 0.001);
        assertEquals(1, cash.getPayments().size());
    }
}