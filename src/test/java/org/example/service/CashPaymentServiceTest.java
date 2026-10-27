package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CashPaymentServiceTest {

    private CashPaymentService service;
    private Bill bill;

    @BeforeEach
    void setUp() {
        service = new CashPaymentService();
        bill = new Bill("ORD-1", 30.0, 10.0);
    }

    @Test
    void exactAmount_ShouldBePaid() {
        Payment payment = service.processPayment(bill, 40.0);
        assertEquals(PaymentStatus.PAID, payment.getStatus());
        assertEquals(PaymentMethod.CASH, payment.getMethod());
        assertEquals(0.0, payment.getChange(), 0.001);
    }

    @Test
    void moreThanBill_ShouldBePaidAndReturnChange() {
        Payment payment = service.processPayment(bill, 50.0);
        assertEquals(PaymentStatus.PAID, payment.getStatus());
        assertEquals(40.0, payment.getAmountDue(), 0.001);
        assertEquals(10.0, payment.getChange(), 0.001);
    }
    @Test
    void zeroOrNegativeAmount_ShouldBeFailed() {
        assertEquals(PaymentStatus.FAILED, service.processPayment(bill, 0.0).getStatus());
        assertEquals(PaymentStatus.FAILED, service.processPayment(bill, -5.0).getStatus());
    }

    @Test
    void nullBill_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> service.processPayment(null, 40.0));
    }

    @Test
    void lessThanBill_ShouldBeFailed() {
        Payment payment = service.processPayment(bill, 30.0);
        assertEquals(PaymentStatus.FAILED, payment.getStatus());
        assertEquals(0.0, payment.getChange(), 0.001);
    }

    @Test
    void recordedPayments_ShouldNotBeModifiableFromOutside() {
        service.processPayment(bill, 40.0);
        assertThrows(UnsupportedOperationException.class, () -> service.getPayments().clear());
    }

    @Test
    void tinyRoundingDifference_ShouldStillBePaid() {
        Bill roundingBill = new Bill("ORD-2", 0.1, 0.2);
        assertEquals(PaymentStatus.PAID, service.processPayment(roundingBill, 0.3).getStatus());
    }
}