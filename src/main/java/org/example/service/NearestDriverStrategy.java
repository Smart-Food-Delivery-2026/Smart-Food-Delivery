package org.example.service;

import org.example.Entities.Driver;

import java.util.List;

public class NearestDriverStrategy implements DriverSelectionStrategy {
   @Override
    public Driver selectDriver(List<Driver> availableDrivers) {
        if (availableDrivers == null || availableDrivers.isEmpty()) {
            return null;
        }

        Driver nearest = availableDrivers.get(0);
        for (Driver driver : availableDrivers) {
            if (driver.getDistanceToRestaurant() < nearest.getDistanceToRestaurant()) {
                nearest = driver;
            }
        }
        return nearest;
    }

}

