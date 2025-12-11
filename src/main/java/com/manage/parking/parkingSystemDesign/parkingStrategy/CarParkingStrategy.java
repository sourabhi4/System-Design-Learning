package com.manage.parking.parkingSystemDesign.parkingStrategy;

import com.manage.parking.parkingSystemDesign.vehicle.VehicleType;

public class CarParkingStrategy implements ParkingFeeStrategy{
    @Override
    public double calculateFee(int duration, DurationType parkingType) {
        return parkingType==DurationType.HOURLY ? duration * 20 : 100;
    }
}
