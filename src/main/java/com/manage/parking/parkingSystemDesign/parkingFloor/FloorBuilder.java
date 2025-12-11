package com.manage.parking.parkingSystemDesign.parkingFloor;

import com.manage.parking.parkingSystemDesign.parkingSpots.BikeSpot;
import com.manage.parking.parkingSystemDesign.parkingSpots.CarSpot;
import com.manage.parking.parkingSystemDesign.parkingSpots.ParkingSpot;

import java.util.ArrayList;
import java.util.List;

public class FloorBuilder {
    private final int floorNumber;
    private final List<ParkingSpot> parkingSpots = new ArrayList<>();

    public FloorBuilder(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public FloorBuilder addCarSpot(int spotNumber){
        parkingSpots.add(new CarSpot(spotNumber));
        return this;
    }

    public FloorBuilder addBikeSpot(int spotNumber){
        parkingSpots.add(new BikeSpot(spotNumber));
        return this;
    }

    public Floor build(){
        return new Floor(floorNumber, this.parkingSpots);
    }
}
