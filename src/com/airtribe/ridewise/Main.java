package com.airtribe.ridewise;

import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.util.*;
import com.airtribe.ridewise.service.*;
import com.airtribe.ridewise.strategy.*;
import com.airtribe.ridewise.exception.NoDriverAvailableException;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService();
        RideMatchingStrategy matchingStrategy = new LeastActiveDriverStrategy();
        FareStrategy fareStrategy = new DefaultFareStrategy();
        RideService rideService = new RideService (riderService, driverService, matchingStrategy, fareStrategy);

        boolean running = true;
        while (running) {

            printMenu();
            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice){

                    case 1 -> addRider(riderService);

                    case 2 -> addDriver(driverService);

                    case 3 -> viewAvailableDrivers(driverService);

                    case 4 -> requestRide(rideService);

                    case 5 -> completeRide(rideService);

                    case 6 -> viewRide(rideService);

                    case 7 -> { running = false;
                    System.out.println("Thank you for using Rider");
                    }

                    default -> System.out.println("Invalid choice");

                }
            }
            catch (Exception e) {
                System.out.println("Invalid choice" + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {

        System.out.println("\n===========RideWise============");

        System.out.println("1. Add Rider");
        System.out.println("2. Add Driver");
        System.out.println("3. View Available Drivers");
        System.out.println("4. Request Ride");
        System.out.println("5. Complete Ride");
        System.out.println("6. View Ride Details");
        System.out.println("7. Exit");
        System.out.println(" Enter your choice: ");

    }

    private static void addRider(RiderService riderService) {

        System.out.println("Enter Rider Name");
        String riderName = scanner.nextLine();
        System.out.println("Enter Location");
        String location = scanner.nextLine();

        System.out.println("Rider Registered ->" + riderService.registerRider( riderName, location));
    }

    private static void addDriver(DriverService driverService) {
        System.out.println("Enter Driver Name");
        String driverName = scanner.nextLine();
        System.out.println("Enter Location");
        String location = scanner.nextLine();
        System.out.println("Vehicle Type:");
        System.out.println("1. BIKE");
        System.out.println("2. AUTO");
        System.out.println("3. CAR");

        int option = Integer.parseInt(scanner.nextLine());

        VehicleType vehicleType;

        switch (option) {
            case 1 -> vehicleType = VehicleType.BIKE;
            case 2 -> vehicleType = VehicleType.AUTO;
            case 3 -> vehicleType = VehicleType.CAR;

            default -> throw new IllegalArgumentException("Invalid Vehicle Type");
        }

        System.out.println("Driver Registered ->" +
                driverService.registerDriver( driverName, location, vehicleType));

    }

    private static void viewAvailableDrivers(DriverService driverService) {

        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        if (availableDrivers.isEmpty()) {
            System.out.println("No drivers available");
            return;
        }

        System.out.println("Available Drivers:");

        for (Driver driver : availableDrivers) {
            System.out.println(driver);

        }
    }

    private static void requestRide(RideService rideService) {
        try{System.out.println("Enter Rider ID");
            int riderId = Integer.parseInt(scanner.nextLine());

            System.out.println("Enter Distance(KM)");
            double distance = Double.parseDouble(scanner.nextLine());

            FareReceipt receipt = rideService.getFareReceipt(riderId, distance);

            System.out.println("Ride Booked Successfully");
            System.out.println(receipt);
        }catch(NoDriverAvailableException e){
            System.out.println(e.getMessage());
        }
    }

    private static void completeRide(RideService rideService) {

        System.out.println("Enter Rider ID");
        int riderId = Integer.parseInt(scanner.nextLine());
        rideService.completeRide(riderId);
        System.out.println("Ride Completed Successfully");
    }

    private static void viewRide(RideService rideService) {
        List<Ride> rides = rideService.getAllRides();
        if (rides.isEmpty()) {
            System.out.println("No rides found");
            return;
        }

        System.out.println("All Rides:");
        for (Ride ride : rides) {
            System.out.println(ride);
        }
    }
}
