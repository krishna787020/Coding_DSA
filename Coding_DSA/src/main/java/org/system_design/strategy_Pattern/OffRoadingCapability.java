package org.system_design.strategy_Pattern;

public class OffRoadingCapability implements DrivingStrategy{
    @Override
    public void drive() {
        System.out.println("OffRoad Driving Capability");
    }
}
