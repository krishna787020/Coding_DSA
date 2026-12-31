package org.system_design.strategy_Pattern;

public class NormalCar extends Vehicle{


    public NormalCar() {
       super(new NormalCapability());
    }
}
