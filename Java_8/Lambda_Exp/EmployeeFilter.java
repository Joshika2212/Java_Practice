import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + department + " " + salary;
    }
}

public class EmployeeFilter {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Arun", "IT", 60000),
            new Employee(2, "Priya", "HR", 45000),
            new Employee(3, "Rahul", "IT", 75000),
            new Employee(4, "Sneha", "Finance", 55000),
            new Employee(5, "Kiran", "IT", 40000)
        );

        List<Employee> result = employees.stream().filter(e -> e.department.equals("IT")).filter(e -> e.salary > 50000).collect(Collectors.toList());

        result.forEach(System.out::println);
    }
}