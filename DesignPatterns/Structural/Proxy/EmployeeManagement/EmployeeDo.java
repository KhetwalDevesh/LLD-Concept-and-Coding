package DesignPatterns.Structural.Proxy.EmployeeManagement;

public class EmployeeDo {
    private int empId;
    private String name;
    private String role;

    public EmployeeDo(int empId, String name, String role){
        this.empId = empId;
        this.name = name;
        this.role = role;
    }

    public int getEmpId(){return empId;}
    public String getName() { return name;}
    public String getRole() { return role;}

    @Override
    public String toString(){
        return "Employee{id=" + empId + ", name=" + name + ", role=" + role + "}";
    }
}
