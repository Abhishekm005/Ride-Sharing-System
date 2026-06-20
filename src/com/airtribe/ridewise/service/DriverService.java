package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.util.IdGenarator;
import com.airtribe.ridewise.model.VehicleType;
import java.util.ArrayList;
import java.util.List;

public class DriverService {

    private final List<Driver> drivers;

    public DriverService(){
        this.drivers = new ArrayList<>();
    }

    public Driver registerDriver(String name, String location, VehicleType vehicleType){

        Driver driver = new Driver(IdGenarator.generateDriverId(), name, location, vehicleType);
        drivers.add(driver);
        return driver;
    }

    public Driver getDriverById(int id){
        for(Driver driver : drivers){
            if(driver.getId() == id){
                return driver;
            }
        }
        return null;
    }

    public List<Driver> getAvailableDrivers(){
        List<Driver> availableDrivers = new ArrayList<>();
        for(Driver driver : drivers){
            if(driver.isAvailable()){
                availableDrivers.add(driver);
            }
        }
        return availableDrivers;
    }

    public void updateAvailability(int driverId, boolean available){
        Driver driver = getDriverById(driverId);
        if(driver != null){
            driver.setAvailable(available);
        }
    }

    public List<Driver> getAllDrivers(){
        return new ArrayList<>(drivers);
    }
}
