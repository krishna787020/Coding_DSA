package org.system_design.strategy_Pattern;

public class NormalCapability implements DrivingStrategy{

    @Override
    public void drive() {
        System.out.println("Normal Driving Capability");
    }
}
