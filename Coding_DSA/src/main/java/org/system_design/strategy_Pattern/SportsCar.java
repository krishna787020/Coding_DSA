package org.system_design.strategy_Pattern;

public class SportsCar extends Vehicle{

    public  SportsCar(){
        super(new SportsCapability());
    }
}
