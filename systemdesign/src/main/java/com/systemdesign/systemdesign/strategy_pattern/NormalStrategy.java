package com.systemdesign.systemdesign.strategy_pattern;

public class NormalStrategy implements DriveStrategy{

    @Override
    public void drive(){
        System.out.println("Driving normal vehicle");
    }
}
