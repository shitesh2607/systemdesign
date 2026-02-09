package Lec3_Strategy_design_pattern.Vehicles;

import Lec3_Strategy_design_pattern.Strategy;
import Lec3_Strategy_design_pattern.Vehicle;

public class OffRoadVehicle extends Vehicle {

    public OffRoadVehicle(Strategy driveStrategy){
        super(driveStrategy);
    }
}
