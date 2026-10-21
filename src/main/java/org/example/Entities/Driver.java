package org.example.Entities;

public class Driver {

    private String id;
    private String name;
    private DriverStatus status;
    private double distanceToRestaurant;
    private double rating;

    public Driver(String id, String name, double distanceToRestaurant, double rating) {
        this.id = id;
        this.name = name;
        this.status = DriverStatus.AVAILABLE;
        this.distanceToRestaurant = distanceToRestaurant;
        this.rating = rating;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public DriverStatus getStatus() { return status; }
    public void setStatus(DriverStatus status) { this.status = status; }
    public double getDistanceToRestaurant() { return distanceToRestaurant; }
    public void setDistanceToRestaurant(double distanceToRestaurant) { this.distanceToRestaurant = distanceToRestaurant; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
}
