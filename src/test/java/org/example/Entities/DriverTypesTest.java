package org.example.Entities;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DriverTypesTest {

    @Test
    void subclass_ShouldKeepBaseDriverData() {
        BicycleDriver driver = new BicycleDriver("B0", "Ahmad", 4.0, 4.5);
        assertEquals("B0", driver.getId());
        assertEquals("Ahmad", driver.getName());
        assertEquals(4.0, driver.getDistanceToRestaurant(), 0.001);
        assertEquals(4.5, driver.getRating(), 0.001);
        assertEquals(DriverStatus.AVAILABLE, driver.getStatus());
    }

    @Test
    void eachType_ShouldReportItsVehicleType() {
        assertEquals("Generic", new Driver("G1", "Ali", 1.0, 4.0).getVehicleType());
        assertEquals("Bicycle", new BicycleDriver("B1", "Ali", 1.0, 4.0).getVehicleType());
        assertEquals("Motorcycle", new MotorcycleDriver("M1", "Ali", 1.0, 4.0).getVehicleType());
        assertEquals("Car", new CarDriver("C1", "Ali", 1.0, 4.0).getVehicleType());
        assertEquals("Electric Vehicle", new ElectricVehicleDriver("E1", "Ali", 1.0, 4.0, 40.0).getVehicleType());
    }

    @Test
    void eachType_ShouldHaveItsOwnSpeed() {
        assertEquals(30.0, new Driver("G1", "Ali", 1.0, 4.0).getAverageSpeedKmh(), 0.001);
        assertEquals(15.0, new BicycleDriver("B1", "Ali", 1.0, 4.0).getAverageSpeedKmh(), 0.001);
        assertEquals(40.0, new MotorcycleDriver("M1", "Ali", 1.0, 4.0).getAverageSpeedKmh(), 0.001);
        assertEquals(50.0, new CarDriver("C1", "Ali", 1.0, 4.0).getAverageSpeedKmh(), 0.001);
        assertEquals(45.0, new ElectricVehicleDriver("E1", "Ali", 1.0, 4.0, 40.0).getAverageSpeedKmh(), 0.001);
    }

    @Test
    void electricDriver_ShouldKeepBatteryRange() {
        ElectricVehicleDriver driver = new ElectricVehicleDriver("E1", "Rami", 1.0, 4.0, 40.0);
        assertEquals(40.0, driver.getBatteryRangeKm(), 0.001);
    }

    @Test
    void electricDriver_ShouldRejectNegativeBatteryRange() {
        assertThrows(IllegalArgumentException.class, () -> new ElectricVehicleDriver("E1", "Rami", 1.0, 4.0, -5.0));
    }

    @Test
    void statusChange_ShouldWorkForEveryType() {
        Driver driver = new CarDriver("C1", "Nour", 1.0, 4.0);
        driver.setStatus(DriverStatus.BUSY);
        assertEquals(DriverStatus.BUSY, driver.getStatus());
    }

    @Test
    void driverReference_ShouldUseTheRealTypeBehavior() {
        List<Driver> drivers = Arrays.asList(
                new BicycleDriver("B1", "Ali", 1.0, 4.0),
                new MotorcycleDriver("M1", "Ali", 1.0, 4.0),
                new CarDriver("C1", "Ali", 1.0, 4.0),
                new ElectricVehicleDriver("E1", "Ali", 1.0, 4.0, 40.0));

        assertEquals("Bicycle", drivers.get(0).getVehicleType());
        assertEquals(15.0, drivers.get(0).getAverageSpeedKmh(), 0.001);
        assertEquals("Motorcycle", drivers.get(1).getVehicleType());
        assertEquals(40.0, drivers.get(1).getAverageSpeedKmh(), 0.001);
        assertEquals("Car", drivers.get(2).getVehicleType());
        assertEquals(50.0, drivers.get(2).getAverageSpeedKmh(), 0.001);
        assertEquals("Electric Vehicle", drivers.get(3).getVehicleType());
        assertEquals(45.0, drivers.get(3).getAverageSpeedKmh(), 0.001);

    }

    @Test
    void estimatedArrival_ShouldDependOnDistanceAndSpeed() {
        assertEquals(5.0, new Driver("D1", "Sami", 2.5, 4.0).getEstimatedArrivalMinutes(), 0.001);
        assertEquals(12.0, new BicycleDriver("B1", "Ali", 3.0, 4.0).getEstimatedArrivalMinutes(), 0.001);
        assertEquals(6.0, new CarDriver("C1", "Nour", 5.0, 4.0).getEstimatedArrivalMinutes(), 0.001);
    }

    @Test
    void atTheSameDistance_FasterVehicleShouldArriveSooner() {
        Driver bicycle = new BicycleDriver("B1", "Ali", 6.0, 4.0);
        Driver motorcycle = new MotorcycleDriver("M1", "Omar", 6.0, 4.0);

        assertTrue(motorcycle.getEstimatedArrivalMinutes() < bicycle.getEstimatedArrivalMinutes());
    }
}