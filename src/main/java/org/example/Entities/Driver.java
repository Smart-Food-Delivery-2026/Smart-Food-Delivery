package org.example.Entities;

public class Driver {
    public static final double DEFAULT_SPEED_KMH = 30.0;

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

    public String getVehicleType() { return "Generic"; }
    public double getAverageSpeedKmh() { return DEFAULT_SPEED_KMH;  }

    public double getEstimatedArrivalMinutes() {return distanceToRestaurant / getAverageSpeedKmh() * 60.0;}

    public boolean canDeliver(Order order) {
        if (order == null) { return false; }
        return canHandle(order.getDeliveryDistanceKm(), totalQuantity(order));
    }

    protected boolean canHandle(double deliveryDistanceKm, int itemCount) { return true; }

    private int totalQuantity(Order order) {
        int total = 0;
        for (OrderItem item : order.getItems()) { total =total+ item.getQuantity(); }
        return total;
    }
}
