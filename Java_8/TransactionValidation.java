
import java.util.function.*;

public class TransactionValidation {
    public static void main(String[] args) {

        Predicate<Double> positive = amount -> amount > 0;
        Predicate<Double> sufficient = amount -> amount <= 10000;

        Predicate<Double> valid = positive.and(sufficient);

        double withdrawal = 5000;

        System.out.println(valid.test(withdrawal)
            ? "Transaction Approved"
            : "Transaction Rejected");
    }
}
