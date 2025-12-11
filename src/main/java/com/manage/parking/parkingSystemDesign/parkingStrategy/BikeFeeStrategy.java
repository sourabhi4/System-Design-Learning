package com.manage.parking.parkingSystemDesign.parkingStrategy;

public class BikeFeeStrategy implements ParkingFeeStrategy{
    @Override
    public double calculateFee(int duration, DurationType parkingType) {
        return parkingType==DurationType.HOURLY ? duration * 10 : 90;
    }
}
