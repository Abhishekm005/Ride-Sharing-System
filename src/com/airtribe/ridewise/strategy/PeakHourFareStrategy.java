package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

public class PeakHourFareStrategy implements FareStrategy{

    private final FareStrategy defaultFareStrategy = new PeakHourFareStrategy();

    private static final double SURGE_MULTIPLIER = 1.5;

    @Override
    public double calculateFare(Ride ride){

        return defaultFareStrategy.calculateFare(ride) * SURGE_MULTIPLIER;
    }
}
