package org.example.Entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {

    @Test
    void nullMethodOrStatus_ShouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Payment("ORD-1", 40.0, 40.0, null, PaymentStatus.PAID));
        assertThrows(IllegalArgumentException.class,
                () -> new Payment("ORD-1", 40.0, 40.0, PaymentMethod.CASH, null));
    }

    @Test
    void failedPayment_ShouldHaveNoChange() {
        Payment payment = new Payment("ORD-1", 40.0, 30.0, PaymentMethod.CASH, PaymentStatus.FAILED);
        assertEquals(0.0, payment.getChange(), 0.001);
    }

    @Test
    void paidPayment_ShouldReturnChange() {
        Payment payment = new Payment("ORD-1", 40.0, 50.0, PaymentMethod.CASH, PaymentStatus.PAID);
        assertEquals(10.0, payment.getChange(), 0.001);
    }

    @Test
    void exactPayment_ShouldHaveNoChange() {
        Payment payment = new Payment("ORD-1", 40.0, 40.0, PaymentMethod.CASH, PaymentStatus.PAID);
        assertEquals(0.0, payment.getChange(), 0.001);
    }
}