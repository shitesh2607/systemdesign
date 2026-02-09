package Lec3_Strategy_design_pattern.Strategies;

import Lec3_Strategy_design_pattern.Strategy;

//Concrete context subclass
public class NormalDrive implements Strategy {

    @Override
    public void drive() {
        System.out.println("Driving Normal Car.");
    }
}
