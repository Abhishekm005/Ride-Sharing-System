package com.airtribe.ridewise.model;

public class Rider {

    private int id;
    private String riderName;
    private String location;

    public Rider(int id, String RiderName, String location) {
        this.id = id;
        this.riderName = RiderName;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public String getRiderName() {
        return riderName;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "Rider{" + "ID: " + id + ", RiderName: " + riderName + ", Location: " + location + '}';
    }
}
