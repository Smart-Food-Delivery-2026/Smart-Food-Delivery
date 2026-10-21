package org.example.service;

import org.example.Entities.Driver;

import java.util.List;

public interface DriverSelectionStrategy {

    Driver selectDriver(List<Driver> availableDrivers);


}
