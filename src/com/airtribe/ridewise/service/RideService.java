package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenarator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RideService {

    private final RiderService riderService;
    private final DriverService driverService;
    private final RideMatchingStrategy rideMatchingStrategy;
    private final FareStrategy fareStrategy;

    private final List<Ride> rides;

    public RideService(RiderService riderService,
                       DriverService driverService,
                       RideMatchingStrategy rideMatchingStrategy,
                       FareStrategy fareStrategy) {

        this.riderService = riderService;
        this.driverService = driverService;
        this.rideMatchingStrategy = rideMatchingStrategy;
        this.fareStrategy = fareStrategy;
        this.rides = new ArrayList<>();
    }

    public FareReceipt getFareReceipt(int riderId, double distance) {

        Rider rider = riderService.getRiderById(riderId);

        if (rider == null) {
            throw new IllegalArgumentException("Rider not found");
        }

        List<Driver> availableDriver = driverService.getAvailableDrivers();

        if (availableDriver.isEmpty()) {
            throw new NoDriverAvailableException("Driver not Available");
        }

        Driver assignedDriver = rideMatchingStrategy.findDriver(rider, availableDriver);

        if (assignedDriver == null) {
            throw new NoDriverAvailableException("Driver not Matched");
        }

        Ride ride = new Ride(IdGenarator.generateRideId(), rider,
                assignedDriver, distance, RideStatus.ASSIGNED);
        assignedDriver.setAvailable(false);

        rides.add(ride);

        double fare = fareStrategy.calculateFare(ride);

        return new FareReceipt(ride.getId(), fare, LocalDateTime.now());

    }

    public void completeRide(int rideId) {

        Ride ride = getRideById(rideId);
        if (ride == null) {
            throw new IllegalArgumentException("Ride not found");
        }

        ride.setRideStatus(RideStatus.COMPLETED);
        Driver driver = ride.getDriver();
        driver.setAvailable(true);
        driver.increaseCompletedRides();
    }


    private Ride getRideById(int rideId) {
        for (Ride ride : rides) {
            if(ride.getId() == rideId){
                return ride;
            }
        }
        return null;
    }

    public List<Ride> getAllRides() {
        return new ArrayList<>(rides);
    }
}
