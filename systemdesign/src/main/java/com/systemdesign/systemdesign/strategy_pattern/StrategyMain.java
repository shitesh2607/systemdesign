package com.systemdesign.systemdesign.strategy_pattern;

public class StrategyMain {

    public static void main(String[] args) {
        Vehicle vehicle=new OffRoadVehicle(new OffroadStrategy());
        vehicle.drive();
    }
}
