package Lec13_Proxy_Design_Pattern;

public class RealObject implements EmployeeDao{

    @Override
    public void getEmployeeInfo(int empId) {
        System.out.println("Fetching emp info for id: "+empId);
    }

    @Override
    public void creatEmployee(EmployeeDo obj) {
        System.out.println("Creating Employee: "+ obj);
    }
}
