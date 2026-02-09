package Lec3_Strategy_design_pattern.Strategies;

import Lec3_Strategy_design_pattern.Strategy;

//Concrete context subclass
public class OffRoadDrive implements Strategy {
    @Override
    public void drive() {
        System.out.println("Driving off road car");
    }
}
