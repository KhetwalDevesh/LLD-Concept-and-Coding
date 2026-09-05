package DesignPatterns.Structural.Proxy.EmployeeManagement;

public interface EmployeeDao {
    void getEmployeeInfo(int empID);
    void createEmployee(EmployeeDo obj);
}
