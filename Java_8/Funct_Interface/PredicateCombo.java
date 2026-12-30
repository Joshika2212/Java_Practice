import java.util.function.Predicate;

public class PredicateCombo {
    public static void main(String[] args) {

        Predicate<Integer> salary = s -> s > 40000;
        Predicate<Integer> experience = e -> e > 3;

        Predicate<Integer> both = salary.and(experience);
        Predicate<Integer> either = salary.or(experience);
        Predicate<Integer> notSalary = salary.negate();

        System.out.println("Both: " + both.test(50000));
        System.out.println("Either: " + either.test(50000));
        System.out.println("Negate: " + notSalary.test(30000));
    }
}