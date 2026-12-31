package org.system_design.strategy_Pattern;

public class Vehicle {

    private DrivingStrategy drivingStrategy;

    public Vehicle(DrivingStrategy drivingStrategy){
        this.drivingStrategy = drivingStrategy;
    }

    public void drive(){
        drivingStrategy.drive();
    }
}
