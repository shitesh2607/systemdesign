package com.systemdesign.systemdesign.strategy_pattern;

public class SportsVehicle extends Vehicle {

    public SportsVehicle(DriveStrategy driveStrategy){
        super(driveStrategy);
    }
}
