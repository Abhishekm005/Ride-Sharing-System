package com.airtribe.ridewise.model;

import java.time.LocalDateTime;

public class FareReceipt {

    private int rideId;
    private double amount;
    private LocalDateTime generatedAt;

    public FareReceipt(int rideId, double amount, LocalDateTime generatedAt) {
        this.rideId = rideId;
        this.amount = amount;
        this.generatedAt = LocalDateTime.now();
    }

    public int getrideId(){
        return rideId;
    }

    public double getamount(){
        return amount;
    }

    public LocalDateTime getGeneratedAt(){
        return generatedAt;
    }

    @Override
    public String toString(){
        return "FareReceipt{" + "RiderID: " + rideId + ", Amount: " + amount +
                ", GeneratedAt: " + generatedAt + '}';
    }
}
