
import java.util.function.*;

public class DiscountEligibility {
    public static void main(String[] args) {

        Predicate<Double> eligible = amount -> amount > 2000;

        double amount = 3500;

        if (eligible.test(amount))
            System.out.println("Discount Eligible");
        else
            System.out.println("Not Eligible");
    }
}
