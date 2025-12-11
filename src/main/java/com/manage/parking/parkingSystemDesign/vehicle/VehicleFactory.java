package com.manage.parking.parkingSystemDesign.vehicle;

import com.manage.parking.parkingSystemDesign.parkingStrategy.BikeFeeStrategy;
import com.manage.parking.parkingSystemDesign.parkingStrategy.CarParkingStrategy;

public class VehicleFactory {
    private VehicleFactory(){};
    public static Vehicle createVehicle(VehicleType type, String license){
        return switch (type){
            case CAR -> new CarVehicle(new CarParkingStrategy(), license);
            case BIKE -> new BikeVehicle(new BikeFeeStrategy(), license);
            default -> throw new IllegalArgumentException("Unsupported vehicle type");
        };
    }
}
