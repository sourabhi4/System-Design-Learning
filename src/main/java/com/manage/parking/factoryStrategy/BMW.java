package com.manage.parking.factoryStrategy;

import org.springframework.stereotype.Service;

@Service
public class BMW implements Vehicle {
    String model;
    public BMW(String model) {
        this.model = model;
    }
    @Override
    public void engine() {
        this.model = "BMW";
        System.out.println("BMW engine started");
    }

    @Override
    public VehicleType getType() {
        return VehicleType.BMW;
    }
}
