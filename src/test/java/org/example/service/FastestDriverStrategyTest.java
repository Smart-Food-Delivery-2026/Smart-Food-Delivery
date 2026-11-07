package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

class FastestDriverStrategyTest {
    private final FastestDriverStrategy strategy = new FastestDriverStrategy();

    @Test
    void shouldSelectTheDriverWhoArrivesFirst() {
        Driver bicycle = new BicycleDriver("B1", "Ali", 2.0, 4.0);
        Driver car = new CarDriver("C1", "Nour", 5.0, 4.0);
        assertSame(car, strategy.selectDriver(Arrays.asList(bicycle, car)));
    }

    @Test
    void shouldReturnTheFirstDriverWhenArrivalTimesAreEqual() {
        Driver first = new CarDriver("C1", "Nour", 5.0, 4.0);
        Driver second = new CarDriver("C2", "Ali", 5.0, 5.0);

        assertSame(first, strategy.selectDriver(Arrays.asList(first, second)));
    }

    @Test
    void emptyOrNullList_ShouldReturnNull() {
        assertNull(strategy.selectDriver(Collections.emptyList()));
        assertNull(strategy.selectDriver(null));
    }
}