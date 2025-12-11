package com.manage.parking.factoryStrategy;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class VehicleFactoy {
    private final Map<VehicleType, Vehicle> vehicleMap;

    public VehicleFactoy(List<Vehicle> vehicles) {
        this.vehicleMap = vehicles.stream()
                .collect(Collectors.toMap(
                        Vehicle::getType,
                        Function.identity()
                ));
    }

    public Vehicle getVehicle(VehicleType type){
        return vehicleMap.get(type);
    }
}
