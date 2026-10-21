package org.example.service;

import org.example.Entities.Driver;
import java.util.List;

public class FastestDriverStrategy implements DriverSelectionStrategy {
    @Override
    public Driver selectDriver(List<Driver> availableDrivers) {
        if (availableDrivers == null || availableDrivers.isEmpty()) {
            return null;
        }

        // نفترض هنا أن الأسرع هو صاحب أعلى تقييم أو أفضل أداء
        Driver fastest = availableDrivers.get(0);
        for (Driver driver : availableDrivers) {
            if (driver.getRating() > fastest.getRating()) {
                fastest = driver;
            }
        }
        return fastest;
    }
}