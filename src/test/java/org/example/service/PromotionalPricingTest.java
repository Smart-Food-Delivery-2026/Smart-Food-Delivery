package org.example.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PromotionalPricingTest {

    @Test
    void defaultConstructor_ShouldApplyTenPercent() {
        assertEquals(5.0, new PromotionalPricing().calculateDiscount(50.0), 0.001);
    }

    @Test
    void nullDiscountStrategy_ShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new PromotionalPricing(null));
    }

    @Test
    void discount_ShouldBeTenPercentOfItems() {
        PromotionalPricing pricing = new PromotionalPricing(new PercentageDiscount(10));
        assertEquals(5.0, pricing.calculateDiscount(50.0), 0.001);
    }

    @Test
    void deliveryFee_ShouldStayTheSame() {
        PromotionalPricing pricing = new PromotionalPricing(new PercentageDiscount(10));
        assertEquals(8.0, pricing.adjustDeliveryFee(8.0), 0.001);
    }

    @Test
    void discount_ShouldBeDelegatedToDiscountStrategy() {
        PromotionalPricing pricing = new PromotionalPricing(total -> 6.0);
        assertEquals(6.0, pricing.calculateDiscount(40.0), 0.001);
    }

    @Test
    void zeroTotal_ShouldGiveZeroDiscount() {
        PromotionalPricing pricing = new PromotionalPricing(new PercentageDiscount(10));
        assertEquals(0.0, pricing.calculateDiscount(0.0), 0.001);
    }

    @Test
    void fullPercentage_ShouldDiscountWholeTotal() {
        PromotionalPricing pricing = new PromotionalPricing(new PercentageDiscount(100));
        assertEquals(50.0, pricing.calculateDiscount(50.0), 0.001);
    }
}