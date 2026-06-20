package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.util.IdGenarator;

import java.util.ArrayList;
import java.util.List;

public class RiderService {

    private final List<Rider> riders;

    public RiderService(){

        this.riders = new ArrayList<>();
    }

    public Rider registerRider(String name, String location){

        Rider rider = new Rider(IdGenarator.generateRiderId(), name, location);
        this.riders.add(rider);
        return rider;
    }

    public Rider getRiderById(int id){
        for (Rider rider : riders){
            if (rider.getId() == id){
                return rider;
            }
        }
        return null;
    }

    public List<Rider> getAllriders(){
        return new ArrayList<>(riders);
    }
}
