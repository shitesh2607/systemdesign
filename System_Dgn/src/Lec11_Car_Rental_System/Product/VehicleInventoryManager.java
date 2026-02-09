package Lec11_Car_Rental_System.Product;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class VehicleInventoryManager {

//    vehicleId → Vehicle
    private final ConcurrentMap<Integer, Vehicle> vehicleList=new ConcurrentHashMap<>();

}
