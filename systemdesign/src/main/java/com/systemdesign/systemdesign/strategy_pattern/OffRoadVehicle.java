package com.systemdesign.systemdesign.strategy_pattern;

public class OffRoadVehicle extends Vehicle{

    public OffRoadVehicle(DriveStrategy driveStrategy){
        super(driveStrategy);
    }
}
