package com.manage.parking.parkingSystemDesign.parkingLot;

import com.manage.parking.parkingSystemDesign.parkingFloor.Floor;
import com.manage.parking.parkingSystemDesign.parkingSpots.ParkingSpot;
import com.manage.parking.parkingSystemDesign.vehicle.Vehicle;
import lombok.Data;

import java.util.List;

@Data
public class ParkingLot {
    private List<Floor> parkingFloors;
    public ParkingLot(List<Floor> parkingSpots) {
        this.parkingFloors = parkingSpots;
    }

    public ParkingSpot parkSpot(Vehicle vehicle){
        for(Floor floor : parkingFloors){
            for(ParkingSpot spot : floor.parkingSpots()){
                if(!spot.isOccupied() && spot.getVehicleType().equals(vehicle.getVehicleType())){
                    spot.parkVehicle(vehicle);
                    System.out.println("Parked on floor " + floor.floorNumber() + " at spot " + spot.getSpotNumber());
                    return spot;
                }
            }
        }
        System.out.println("No available spot for " + vehicle.getVehicleType());
        return null;
    }

    public void vacateSpot(ParkingSpot spot){
        spot.vacate();
    }
}
