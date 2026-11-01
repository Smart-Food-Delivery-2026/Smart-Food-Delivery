package org.example.Entities;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ScheduledOrderTest {
    @Test
    void scheduledOrder_ShouldAcceptFutureDeliveryTime() {

        LocalDateTime futureTime = LocalDateTime.now().plusHours(2);

        ScheduledOrder order = new ScheduledOrder(
                "ORD-1",
                new Restaurant("Rest1", true),
                "Rafidia",
                futureTime
        );

        assertEquals(futureTime, order.getScheduledDeliveryTime());
    }

    @Test
    void scheduledOrder_ShouldRejectPastDeliveryTime() {

        LocalDateTime pastTime = LocalDateTime.now().minusHours(1);

        assertThrows(IllegalArgumentException.class, () ->
                new ScheduledOrder(
                        "ORD-2",
                        new Restaurant("Rest1", true),
                        "Rafidia",
                        pastTime
                )
        );
    }

    @Test
    void scheduledOrder_ShouldRejectNullDeliveryTime() {

        assertThrows(IllegalArgumentException.class, () ->
                new ScheduledOrder(
                        "ORD-3",
                        new Restaurant("Rest1", true),
                        "Rafidia",
                        null
                )
        );
    }
}
