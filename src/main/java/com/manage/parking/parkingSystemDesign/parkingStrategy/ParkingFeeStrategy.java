package com.manage.parking.parkingSystemDesign.parkingStrategy;

import com.manage.parking.parkingSystemDesign.vehicle.VehicleType;

public interface ParkingFeeStrategy {
    double calculateFee(int duration, DurationType parkingType);
}
