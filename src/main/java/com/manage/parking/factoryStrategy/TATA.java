package com.manage.parking.factoryStrategy;

import org.springframework.stereotype.Service;

@Service
public class TATA implements Vehicle {
    @Override
    public void engine() {
        System.out.println("TATA engine started");
    }

    @Override
    public VehicleType getType() {
        return VehicleType.TATA;
    }
}
