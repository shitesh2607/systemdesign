package Lec13_Proxy_Design_Pattern;

public class EmpManagerClient {
    static void main() {
        EmployeeDaoProxy userProxyObj=new EmployeeDaoProxy("ADMIN");
        userProxyObj.getEmployeeInfo(1);
        userProxyObj.creatEmployee(new EmployeeDo());
    }
}
