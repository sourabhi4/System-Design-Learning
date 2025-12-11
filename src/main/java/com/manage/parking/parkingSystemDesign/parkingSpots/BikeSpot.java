package com.manage.parking.parkingSystemDesign.parkingSpots;

import com.manage.parking.parkingSystemDesign.vehicle.Vehicle;
import com.manage.parking.parkingSystemDesign.vehicle.VehicleType;

public class BikeSpot extends ParkingSpot {
    public BikeSpot(int spotNumber) {
        super(spotNumber, VehicleType.BIKE);
    }
}
