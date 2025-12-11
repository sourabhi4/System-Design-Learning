package com.manage.parking.parkingSystemDesign.parkingSpots;


import com.manage.parking.parkingSystemDesign.vehicle.Vehicle;
import com.manage.parking.parkingSystemDesign.vehicle.VehicleType;

public class CarSpot extends ParkingSpot {
    public CarSpot(int spotNumber) {
        super(spotNumber, VehicleType.CAR);
    }
}
