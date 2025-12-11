package com.manage.parking.factoryStrategy;

import org.springframework.stereotype.Service;

@Service
public class VehicleShutdownMethod {
    private final VehicleFactoy vehicleCreation;

    public VehicleShutdownMethod(VehicleFactoy vehicleCreation) {
        this.vehicleCreation = vehicleCreation;
    }

    public void shutDown(VehicleType type){
        Vehicle vehicle = vehicleCreation.getVehicle(type);
        vehicle.engine();
    }
}
