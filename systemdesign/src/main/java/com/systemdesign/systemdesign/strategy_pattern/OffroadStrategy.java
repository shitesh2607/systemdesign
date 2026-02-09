package com.systemdesign.systemdesign.strategy_pattern;

public class OffroadStrategy implements DriveStrategy{

    @Override
    public void drive(){
        System.out.println("Driving off-road vehicle.");
    }
}
