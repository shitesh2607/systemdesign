package Lec13_Proxy_Design_Pattern;

public class EmployeeDaoProxy implements EmployeeDao{
    private EmployeeDao employeeDao;
    private String clientRoles;

    public EmployeeDaoProxy(String clientRoles){
        this.employeeDao=new RealObject();
        this.clientRoles=clientRoles;
    }

    @Override
    public void getEmployeeInfo(int empId) {
        if(clientRoles.equals("ADMIN") || clientRoles.equals("USER")){
            employeeDao.getEmployeeInfo(empId);
        }else {
            throw new RuntimeException("Access Denied!!");
        }
    }

    @Override
    public void creatEmployee(EmployeeDo obj) {
        if(clientRoles.equals("ADMIN")){
            employeeDao.creatEmployee(obj);
        }else{
            throw new RuntimeException("Access Denied.");
        }
    }
}
