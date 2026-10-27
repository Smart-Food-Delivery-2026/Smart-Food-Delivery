package org.example.Entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BillTest {

    @Test
    void finalTotal_ShouldSubtractDiscountAndAddFee() {
        Bill bill = new Bill("ORD-1", 30.0, 3.0, 10.0);
        assertEquals(37.0, bill.getFinalTotal(), 0.001);
    }

    @Test
    void threeArgConstructor_ShouldHaveZeroDiscount() {
        Bill bill = new Bill("ORD-1", 30.0, 10.0);
        assertEquals(0.0, bill.getDiscount(), 0.001);
        assertEquals(40.0, bill.getFinalTotal(), 0.001);
    }

    @Test
    void invalidDiscount_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new Bill("ORD-1", 30.0, -1.0, 10.0));
        assertThrows(IllegalArgumentException.class, () -> new Bill("ORD-1", 30.0, 31.0, 10.0));
    }

    @Test
    void toString_ShouldShowDiscount() {
        String text = new Bill("ORD-1", 30.0, 3.0, 10.0).toString();
        assertTrue(text.contains("Discount: 3.00"));
        assertTrue(text.contains("Final total: 37.00"));
    }
}