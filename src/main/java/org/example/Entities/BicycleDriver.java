package org.example.Entities;

public class BicycleDriver extends Driver {
    public static final double AVERAGE_SPEED_KMH = 15.0;
    public static final double MAX_DISTANCE_KM = 3.0;
    public static final int MAX_ITEMS = 5;

    public BicycleDriver(String id, String name, double distanceToRestaurant, double rating) {
        super(id, name, distanceToRestaurant, rating);
    }

    @Override
    public String getVehicleType() { return "Bicycle"; }

    @Override
    public double getAverageSpeedKmh() { return AVERAGE_SPEED_KMH; }

    @Override
    protected boolean canHandle(double deliveryDistanceKm, int itemCount) {
        return deliveryDistanceKm <= MAX_DISTANCE_KM && itemCount <= MAX_ITEMS;
    }
}