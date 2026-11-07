package org.example.Entities;

public class ElectricVehicleDriver extends Driver {
    public static final double AVERAGE_SPEED_KMH = 45.0;
    private final double batteryRangeKm;
    public static final int MAX_ITEMS = 20;

    public ElectricVehicleDriver(String id, String name, double distanceToRestaurant, double rating, double batteryRangeKm) {
        super(id, name, distanceToRestaurant, rating);
        if (batteryRangeKm < 0) {throw new IllegalArgumentException("Battery range can not be negative.");}
        this.batteryRangeKm = batteryRangeKm;
    }

    public double getBatteryRangeKm() { return batteryRangeKm; }

    @Override
    public String getVehicleType() { return "Electric Vehicle"; }

    @Override
    public double getAverageSpeedKmh() { return AVERAGE_SPEED_KMH; }

    @Override
    protected boolean canHandle(double deliveryDistanceKm, int itemCount) {
        double totalTripKm = getDistanceToRestaurant() + deliveryDistanceKm;
        return totalTripKm <= batteryRangeKm && itemCount <= MAX_ITEMS;
    }

}