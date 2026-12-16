
@FunctionalInterface
interface BonusCalculator {
    double calculate(double salary);
}

public class Main {
    public static void main(String[] args) {

        BonusCalculator b = salary -> salary * 0.10;

        double salary = 50000;

        System.out.println("Annual Bonus: " + b.calculate(salary));
    }
}

