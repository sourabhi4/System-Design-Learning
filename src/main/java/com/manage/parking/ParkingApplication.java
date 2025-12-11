package com.manage.parking;

import com.manage.parking.parkingSystemDesign.parkingFloor.Floor;
import com.manage.parking.parkingSystemDesign.parkingFloor.FloorBuilder;
import com.manage.parking.parkingSystemDesign.parkingLot.ParkingLot;
import com.manage.parking.parkingSystemDesign.parkingSpots.ParkingSpot;
import com.manage.parking.parkingSystemDesign.parkingStrategy.DurationType;
import com.manage.parking.parkingSystemDesign.payment.CreditCard;
import com.manage.parking.parkingSystemDesign.payment.PaymentStrategy;
import com.manage.parking.parkingSystemDesign.payment.PaymentTypes;
import com.manage.parking.parkingSystemDesign.vehicle.Vehicle;
import com.manage.parking.parkingSystemDesign.vehicle.VehicleFactory;
import com.manage.parking.parkingSystemDesign.vehicle.VehicleType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.List;

@SpringBootApplication
public class ParkingApplication{
    public static void main(String[] args) {
        Floor floor1 = new FloorBuilder(1)
                .addCarSpot(101)
                .addCarSpot(102)
                .build();

        Floor floor2 = new FloorBuilder(2)
                .addCarSpot(201)
                .addBikeSpot(202)
                .build();

        ParkingLot parkingLot = new ParkingLot(List.of(floor1, floor2));

        PaymentStrategy paymentProcessor = new PaymentStrategy(List.of(new CreditCard()));

        Vehicle car = VehicleFactory.createVehicle(VehicleType.CAR, "CAR-123");
        Vehicle bike = VehicleFactory.createVehicle(VehicleType.BIKE, "BIKE-999");

        ParkingSpot carSpot = parkingLot.parkSpot(car);
        ParkingSpot bikeSpot = parkingLot.parkSpot(bike);

        if(carSpot!=null){
            double carFee = car.getParkingFeeStrategy().calculateFee(2, DurationType.HOURLY);
            System.out.println("\n--- Checkout: " + car.getLicensePlate() + " ---");
            paymentProcessor.payAmount(PaymentTypes.CARD, carFee);
            System.out.println("Car with vehicle number "+car.getLicensePlate()+" has to pay: $"+carFee);
            parkingLot.vacateSpot(carSpot);
            System.out.println("Car with vehicle number "+car.getLicensePlate()+" has vacated the spot number "+carSpot.getSpotNumber());
        }
        
        if(bikeSpot!=null){
            double bikeFee = bike.getParkingFeeStrategy().calculateFee(1, DurationType.DAILY);
            paymentProcessor.payAmount(PaymentTypes.CARD, bikeFee);
            System.out.println("Bike with vehicle number "+bike.getLicensePlate()+" has to pay: $"+bikeFee);
            parkingLot.vacateSpot(bikeSpot);
            System.out.println("Bike with vehicle number "+bike.getLicensePlate()+" has vacated the spot number "+bikeSpot.getSpotNumber());
        }
	}

}
