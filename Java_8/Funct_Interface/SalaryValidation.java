import java.util.function.Predicate;

public class SalaryValidation {
    public static void main(String[] args) {

        Predicate<Double> validSalary = salary -> salary > 30000;

        System.out.println(validSalary.test(45000.0));
        System.out.println(validSalary.test(25000.0));
    }
}