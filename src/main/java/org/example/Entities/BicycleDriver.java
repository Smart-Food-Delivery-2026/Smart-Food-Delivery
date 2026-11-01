package org.example.Entities;

public class BicycleDriver extends Driver {
    public static final double AVERAGE_SPEED_KMH = 15.0;

    public BicycleDriver(String id, String name, double distanceToRestaurant, double rating) {
        super(id, name, distanceToRestaurant, rating);
    }

    @Override
    public String getVehicleType() { return "Bicycle"; }

    @Override
    public double getAverageSpeedKmh() { return AVERAGE_SPEED_KMH; }
}