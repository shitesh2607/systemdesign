package Lec16_Null_Object_Design_Pattern.Solution;


import Lec16_Null_Object_Design_Pattern.Bike;
import Lec16_Null_Object_Design_Pattern.Car;
import Lec16_Null_Object_Design_Pattern.Vehicle;

public class VehicleFactory {

    public static Vehicle getVehicle(String type) {
        if (type.equals("car")) {
            return new Car("Toyota", "Red", 5, 60, true);
        } else if (type.equals("bike")) {
            return new Bike("Yamaha", "Black", 60);
        } else {
            return new NullVehicle(); // THE SOLUTION
        }
    }
}
