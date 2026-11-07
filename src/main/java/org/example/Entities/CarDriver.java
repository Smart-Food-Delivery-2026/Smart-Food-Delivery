package org.example.Entities;

public class CarDriver extends Driver{
    public static final double AVERAGE_SPEED_KMH = 50.0;
    public static final int MAX_ITEMS = 30;

    public CarDriver(String id, String name, double distanceToRestaurant, double rating) {
        super(id, name, distanceToRestaurant, rating);
    }

    @Override
    public String getVehicleType() { return "Car"; }

    @Override
    public double getAverageSpeedKmh() { return AVERAGE_SPEED_KMH; }

    @Override
    protected boolean canHandle(double deliveryDistanceKm, int itemCount) {
        return itemCount <= MAX_ITEMS;
    }
}
