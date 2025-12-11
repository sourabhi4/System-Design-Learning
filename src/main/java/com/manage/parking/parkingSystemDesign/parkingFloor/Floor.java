package com.manage.parking.parkingSystemDesign.parkingFloor;

import com.manage.parking.parkingSystemDesign.parkingSpots.ParkingSpot;

import java.util.List;

public record Floor(int floorNumber, List<ParkingSpot> parkingSpots) {
}
