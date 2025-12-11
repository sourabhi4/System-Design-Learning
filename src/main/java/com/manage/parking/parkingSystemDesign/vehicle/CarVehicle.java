package com.manage.parking.parkingSystemDesign.vehicle;


import com.manage.parking.parkingSystemDesign.parkingStrategy.ParkingFeeStrategy;

public class CarVehicle extends Vehicle {
    public CarVehicle(ParkingFeeStrategy parkingFeeStrategy, String licensePlate) {
        super(parkingFeeStrategy, licensePlate, VehicleType.CAR);
    }
}
