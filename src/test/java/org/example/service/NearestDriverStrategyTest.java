package org.example.service;

import org.example.Entities.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

class NearestDriverStrategyTest {

    private final NearestDriverStrategy strategy = new NearestDriverStrategy();

    @Test
    void shouldSelectTheDriverWithTheSmallestDistance() {
        Driver far = new Driver("D1", "Ahmad", 5.0, 4.0);
        Driver near = new Driver("D2", "Mohammad", 1.0, 3.0);
        Driver middle = new Driver("D3", "Ali", 3.0, 5.0);

        assertSame(near, strategy.selectDriver(Arrays.asList(far, near, middle)));
    }

    @Test
    void shouldReturnTheFirstDriverWhenDistancesAreEqual() {
        Driver first = new Driver("D1", "Ahmad", 2.0, 4.0);
        Driver second = new Driver("D2", "Mohammad", 2.0, 5.0);

        assertSame(first, strategy.selectDriver(Arrays.asList(first, second)));
    }

    @Test
    void emptyOrNullList_ShouldReturnNull() {
        assertNull(strategy.selectDriver(Collections.emptyList()));
        assertNull(strategy.selectDriver(null));
    }
}