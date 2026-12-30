/*
Scenario: Employee Payroll Management System
A company maintains employee records.

Each employee has:
- Employee ID
- Name
- Department
- Salary
Your task is to sort employees based on the following business requirements.

Requirements:
1. Sort employees by salary in ascending order.
2. If two employees have the same salary, sort them alphabetically by name.
3. If two employees have the same salary and name, sort them by employee ID in ascending order.
4. Employees with a salary of zero should appear at the end.
5. Do not modify the original employee list.
*/

import java.util.*;

public class EmployeeSorting {
    public static void main(String[] args){
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(105, "Rahul", "IT", 45000));
        employees.add(new Employee(102, "Anu", "HR", 30000));
        employees.add(new Employee(103, "Kiran", "IT", 45000));
        employees.add(new Employee(101, "Anu", "Finance", 30000));
        employees.add(new Employee(104, "Priya", "HR", 0));
        employees.add(new Employee(106, "Rahul", "Finance", 45000));

        List<Employee> sorted = new ArrayList<>(employees);
        sorted.sort((e1,e2) -> {
            int zero = Boolean.compare(e1.getSalary() == 0,e2.getSalary() == 0);
            if (zero != 0) return zero;
            int sal = Double.compare(e1.getSalary(),e2.getSalary());
            if(sal != 0) return sal;
            int n = e1.getName().compareTo(e2.getName());
            if(n != 0) return n;
            return Integer.compare(e1.getID(),e2.getID());
        });
        sorted.forEach(e ->
            System.out.println(e.id+" "+e.name+" "+e.department+" "+e.salary));
    }
}
/*
sorted.sort(
    Comparator.comparing((Employee e) -> e.getSalary() == 0)
        .thenComparingDouble(Employee::getSalary)
        .thenComparing(Employee::getName)
        .thenComparingInt(Employee::getID)
);
*/