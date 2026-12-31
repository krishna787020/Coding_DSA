package org.system_design.strategy_Pattern;

public class FamilyCar extends Vehicle{

    public FamilyCar(){
        super(new NormalCapability());
    }
}
