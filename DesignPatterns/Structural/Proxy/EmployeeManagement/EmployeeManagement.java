package DesignPatterns.Structural.Proxy.EmployeeManagement;

public class EmployeeManagement {
    public static void main(String[] args){
        System.out.println("=== Proxy Design Pattern ===");
        EmployeeDao userProxyObj = new EmployeeDaoProxy("USER");
        userProxyObj.getEmployeeInfo(1);
        try {
            userProxyObj.createEmployee(new EmployeeDo(1, "Amit", "ADMIN"));
        } catch (RuntimeException e) {
            System.out.println("USER createEmployee: " + e.getMessage());
        }

        // ADMIN - can read + create
        EmployeeDao adminProxy = new EmployeeDaoProxy("ADMIN");
        adminProxy.getEmployeeInfo(1);       // ✓ allowed
        adminProxy.createEmployee(new EmployeeDo(1, "John", "DEV"));  // ✓ allowed

    }
}
