package Lec16_Null_Object_Design_Pattern.Problem;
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
            return null; // THE PROBLEM
        }
    }
}