package org.example.Entities;

public class MotorcycleDriver extends Driver{
    public static final double AVERAGE_SPEED_KMH = 40.0;

    public MotorcycleDriver(String id, String name, double distanceToRestaurant, double rating) {
        super(id, name, distanceToRestaurant, rating);
    }

    @Override
    public String getVehicleType() { return "Motorcycle"; }

    @Override
    public double getAverageSpeedKmh() { return AVERAGE_SPEED_KMH; }

}
