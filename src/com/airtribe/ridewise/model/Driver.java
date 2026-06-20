package com.airtribe.ridewise.model;

public class Driver {

    private int id;
    private String driverName;
    private String currentLocation;
    private boolean available;
    private int completedRides;
    private VehicleType vehicleType;

    public Driver(int id, String driverName, String currentLocation,
                  VehicleType vehicleType) {

        this.id = id;
        this.driverName = driverName;
        this.currentLocation = currentLocation;
        this.available = true;
        this.completedRides = 0;
        this.vehicleType = vehicleType;
    }

    public int getId() {
        return id;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getCompletedRides() {
        return completedRides;
    }

    public void increaseCompletedRides(){
        completedRides++;
    }

    @Override
    public String toString() {
        return "Driver{" + "ID: " + id + ", Name: " + driverName + '\'' +
                ", Location: " + currentLocation +  '\'' + ", Available: " + available +
                ", CompletedRides: " + completedRides + ", VehicleType: " + vehicleType + '}';
    }
}
