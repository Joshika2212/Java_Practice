/*
Problem statement:

A company wants to identify employees eligible for a salary increment. An employee is eligible if their salary is at least ₹30,000 and their experience is at least 2 years.

Create an employee list and use Predicate<Employee> to filter eligible employees.
*/
import java.util.*;
import java.util.function.*;

class Employee {
    int id;
    String name;
    double salary;
    int experience;

    Employee(int id, String name, double salary, int experience) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.experience = experience;
    }
}

public class EmployeeEligibility {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", 45000, 3));
        employees.add(new Employee(102, "Anu", 25000, 2));
        employees.add(new Employee(103, "Kiran", 55000, 5));
        employees.add(new Employee(104, "Priya", 30000, 1));
        employees.add(new Employee(105, "Meena", 35000, 4));

        Predicate<Employee> eligible =e -> e.salary >= 30000 && e.experience >= 2;

        employees.stream().filter(eligible).forEach(e -> System.out.println(e.name + " - " + e.salary));
    }
}
