package Lec3_Strategy_design_pattern;

import Lec3_Strategy_design_pattern.Strategies.NormalDrive;
import Lec3_Strategy_design_pattern.Strategies.OffRoadDrive;
import Lec3_Strategy_design_pattern.Vehicles.NormalVehicle;
import Lec3_Strategy_design_pattern.Vehicles.OffRoadVehicle;

public class Main {
    static void  main() {

        System.out.println("##### Strategy Design Pattern #####");

        System.out.println("#### Example: Vehicle Drive Modes ####");

        Vehicle vehicle=new NormalVehicle(new NormalDrive());
        vehicle.drive();

        vehicle=new OffRoadVehicle(new OffRoadDrive());
        vehicle.drive();

    }
}
