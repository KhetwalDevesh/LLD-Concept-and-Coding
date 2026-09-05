package DesignPatterns.Structural.Proxy.EmployeeManagement;

public class EmployeeDaoImpl implements EmployeeDao {
    public void getEmployeeInfo(int empID){
        System.out.println("Fetching employee info for ID: " + empID);
    }
    public void createEmployee(EmployeeDo obj){
        System.out.println("Creating employee: " + obj);
    }
}
