package com.manage.parking.parkingSystemDesign.vehicle;

import com.manage.parking.parkingSystemDesign.parkingStrategy.ParkingFeeStrategy;

public class BikeVehicle extends Vehicle {
    public BikeVehicle(ParkingFeeStrategy parkingFeeStrategy, String licensePlate) {
        super(parkingFeeStrategy, licensePlate, VehicleType.BIKE);
    }
}
