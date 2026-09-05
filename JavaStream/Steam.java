package JavaStream;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Steam {
    static class Employee {
    private int    id;
    private String name;
    private String department;
    private String role;
    private double salary;
    private int    age;
    private int    yearsOfExperience;
    private boolean active;

    // constructor, getters
    public Employee(int id, String name, String department, String role, double salary, int age, int yoe, boolean active){
        this.id = id;
        this.name = name;
        this.department = department;
        this.role = role;
        this.salary = salary;
        this.age = age;
        this.yearsOfExperience = yoe;
        this.active = active;
    }

    public boolean isActive(){
        return active;
    }

    public String getName(){
        return name;
    }

    public String getDepartment(){
        return department;
    }

    public double getSalary(){
        return salary;
    }

    public String getRole(){
        return role;
    }

    public int getYearsOfExperience(){
        return yearsOfExperience;
    }

    @Override
public String toString() {
    return name + " (" + role + ", " + department + ", yoe=" + yearsOfExperience + ")";
}
}

public static void main(String[] args){
    List<Employee> employees = List.of(
    new Employee(1,  "Alice",   "Engineering", "SDE1",    60000,  25, 2,  true),
    new Employee(2,  "Bob",     "Engineering", "SDE2",    90000,  28, 5,  true),
    new Employee(3,  "Charlie", "HR",          "Manager", 80000,  35, 10, true),
    new Employee(4,  "Diana",   "Engineering", "SDE3",    120000, 32, 8,  true),
    new Employee(5,  "Eve",     "Marketing",   "Lead",    75000,  30, 6,  false),
    new Employee(6,  "Frank",   "HR",          "SDE1",    55000,  24, 1,  true),
    new Employee(7,  "Grace",   "Engineering", "SDE2",    95000,  29, 5,  true),
    new Employee(8,  "Hank",    "Marketing",   "Manager", 85000,  40, 15, true),
    new Employee(9,  "Ivy",     "Engineering", "SDE3",    130000, 33, 9,  false),
    new Employee(10, "Jack",    "HR",          "Lead",    70000,  27, 4,  true)
);

// Filter + Sort + Collect
// filter active + Engineering, sort by salary descending collect to list
    List<Employee>result1 = employees.stream().filter(e -> e.isActive() && e.getDepartment().equals("Engineering"))
    .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
    .collect(Collectors.toList());
    System.out.println("employees" + result1);

    // 2. GroupingBy
    // Group employees by department, get count of each
    Map<String, Long> result2 = employees.stream()
                           .collect(Collectors.groupingBy(
                            Employee::getDepartment,
                            Collectors.counting()
                           ));
    System.out.println("employees by department: " + result2);

    // 3. GroupingBy + Averaging Double
    Map<String, Double>result3 = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
    System.out.println("average salaries by department: " + result3);

    // 4. Given a list of departments, get all unique roles across all employees
    List<String>result4 = employees.stream().map(e->e.role).distinct().collect(Collectors.toList());
    System.out.println("all unique roles: " + result4);

    // Problem 5 — Partitioning
    // Partition employees into senior (exp >= 5) and junior (exp < 5)
    Map<Boolean, List<Employee>>result5 = employees.stream().collect(Collectors.partitioningBy(e -> e.getYearsOfExperience() >= 5));
    System.out.println("Seniors (yoe >= 5) : " + result5.get(true));
    System.out.println("Seniors (yoe < 5) : " + result5.get(false));

    // Reduce
    // Find total salary of all employees
    double totalSalary = employees.stream().filter(e -> e.isActive()).map(Employee::getSalary).reduce(0.0, Double::sum);
    System.out.println("total salary: " + totalSalary);

    double totalSalary2 = employees.stream().filter(e -> e.isActive()).mapToDouble(Employee::getSalary).sum();
    System.out.println("total salary: " + totalSalary2);

    // Max/Min
    Map<String, Optional<String>>result6 = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)), opt -> opt.map(e -> "Name: " + e.getName() +  " Salary: " + e.getSalary()))));
    System.out.println("max salaries: " + result6);

    // Chained Sorting
    
}

};
