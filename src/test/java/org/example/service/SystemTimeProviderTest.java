package org.example.service;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class SystemTimeProviderTest {

    @Test
    void now_ShouldReturnCurrentTime() {
        LocalDateTime before = LocalDateTime.now();
        LocalDateTime result = new SystemTimeProvider().now();
        LocalDateTime after = LocalDateTime.now();

        assertFalse(result.isBefore(before));
        assertFalse(result.isAfter(after));
    }
}