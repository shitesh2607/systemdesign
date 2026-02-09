package Lec11_Car_Rental_System.Product;

public class Vehicle {
    private final int vehicleId;
    private final String vehicleNumber;
    private volatile VehicleStatus vehicleStatus;
    private final VehicleType vehicleType;
    private  double rentCost;

    /* we can add more properties like below if required
        private String companyName;
        private String modelName;
        private int kmDriven;
        private int average;
        private int cc;
        private int noOfSeat;
    */

    public Vehicle(int vehicleId, String vehicleNumber, VehicleStatus vehicleStatus, VehicleType vehicleType, double rentCost) {
        this.vehicleId = vehicleId;
        this.vehicleNumber=vehicleNumber;
        this.vehicleStatus=vehicleStatus;
        this.vehicleType=vehicleType;
        this.rentCost=rentCost;
    }

    //--------------Getters----------------
    public int getVehicleId(){
        return this.vehicleId;
    }

    public double getRentCost() {
        return rentCost;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleStatus getVehicleStatus() {
        return vehicleStatus;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
    //-----------Setters-------------

    public void setVehicleStatus(VehicleStatus vehicleStatus){
        this.vehicleStatus=vehicleStatus;
    }

    public void setRentCost(double rentCost){
        this.rentCost=rentCost;
    }


}
