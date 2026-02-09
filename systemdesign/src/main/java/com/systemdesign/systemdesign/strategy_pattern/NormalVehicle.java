package com.systemdesign.systemdesign.strategy_pattern;

public class NormalVehicle extends Vehicle{

    public NormalVehicle(DriveStrategy driveStrategy){
        super(driveStrategy);
    }
}
