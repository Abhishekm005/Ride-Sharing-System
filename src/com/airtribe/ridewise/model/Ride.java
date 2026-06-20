package com.airtribe.ridewise.model;

public class Ride {

    private int id;
    private Rider rider;
    private Driver driver;
    private double distance;
    private RideStatus rideStatus;

    public Ride(int id, Rider rider, Driver driver, double distance, RideStatus rideStatus) {
        this.id = id;
        this.rider = rider;
        this.driver = driver;
        this.distance = distance;
        this.rideStatus = RideStatus.REQUESTED;
    }

    public int getId() {
        return id;
    }

    public Rider getRider() {
        return rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public double getDistance() {
        return distance;
    }

    public RideStatus getRideStatus() {
        return rideStatus;
    }

    public void setRideStatus(RideStatus rideStatus) {
        this.rideStatus = rideStatus;
    }

    @Override
    public String toString() {
        return "Ride{" + "ID: " + id + ", Rider: " + rider.getRiderName() + ", Drivver = " +
                driver.getDriverName() + ", Distance = " + distance + ", Status: " + rideStatus + '}';
    }
}
