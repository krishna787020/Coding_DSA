package org.system_design.strategy_Pattern;

public class SportsCapability implements  DrivingStrategy{

    @Override
    public void drive() {
        System.out.println("Sports Capability");
    }
}
