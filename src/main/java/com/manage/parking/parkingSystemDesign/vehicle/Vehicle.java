package com.manage.parking.parkingSystemDesign.vehicle;

import com.manage.parking.parkingSystemDesign.parkingStrategy.ParkingFeeStrategy;
import lombok.Getter;

@Getter
public abstract class Vehicle {
    private ParkingFeeStrategy parkingFeeStrategy;
    private String licensePlate;
    private VehicleType vehicleType;

    public Vehicle(ParkingFeeStrategy parkingFeeStrategy, String licensePlate, VehicleType vehicleType) {
        this.parkingFeeStrategy = parkingFeeStrategy;
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
    }
}
