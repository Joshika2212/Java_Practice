
import java.util.*;

public class EmployeeAttendance {
    public static void main(String[] args) {

        ArrayList<String> employees = new ArrayList<>();

        employees.add("Arun");
        employees.add("Priya");
        employees.add("Rahul");
        employees.add("Sneha");

        employees.forEach(name ->
            System.out.println("Employee: " + name));
    }
}
