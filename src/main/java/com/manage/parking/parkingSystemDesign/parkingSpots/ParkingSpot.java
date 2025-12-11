package com.manage.parking.parkingSystemDesign.parkingSpots;

import com.manage.parking.parkingSystemDesign.vehicle.Vehicle;
import com.manage.parking.parkingSystemDesign.vehicle.VehicleType;
import lombok.Data;

@Data
public abstract class ParkingSpot {
    private boolean isOccupied;
    private Vehicle vehicle;
    private int spotNumber;
    private VehicleType vehicleType;

    public ParkingSpot(int spotNumber, VehicleType vehicleType) {
        this.isOccupied = false;
        this.spotNumber = spotNumber;
        this.vehicleType = vehicleType;
    }

    public boolean parkVehicle(Vehicle vehicle) {
        if(isOccupied){
            System.out.println("Spot " + spotNumber + " is already occupied.");
            return false;
        }
        if(!vehicle.getVehicleType().equals(this.vehicleType)){
            System.out.println("Invalid vehicle type for Spot " + spotNumber);
            return false;
        }else{
            this.vehicle = vehicle;
            this.isOccupied = true;
            return true;
        }
    }

    public void vacate(){
        if(!isOccupied()){
            System.out.println("Spot " + spotNumber + " is already free.");
            return;
        }
        this.vehicle = null;
        this.isOccupied = false;
    }
}
