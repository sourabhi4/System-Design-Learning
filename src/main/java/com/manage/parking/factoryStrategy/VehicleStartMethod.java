package com.manage.parking.factoryStrategy;

import org.springframework.stereotype.Service;

@Service
public class VehicleStartMethod {
    private final VehicleFactoy vehicleCreation;

    public VehicleStartMethod(VehicleFactoy vehicleCreation) {
        this.vehicleCreation = vehicleCreation;
    }

    public void startEngine(VehicleType type){
        Vehicle vehicle = vehicleCreation.getVehicle(type);
        vehicle.engine();
    }
}
