package Lec3_Strategy_design_pattern;

public class Vehicle {

    private Strategy driveStrategy;

    //Constructor injection
    public Vehicle(Strategy driveStrategy){
        this.driveStrategy=driveStrategy;
    }

    public void drive(){
        System.out.println("\n"+this.getClass().getSimpleName()+": ");
        driveStrategy.drive();
    }
}
