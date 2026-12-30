/*
Problem statement:
A bank charges different transaction fees depending on the transaction amount and account type.
Account type	Transaction fee
Savings     	1%
Current     	2%
Premium     	0.5%
*/
import java.util.function.*;

public class TransactionFee {
    public static void main(String[] args) {

        BiFunction<Double, String, Double> calculateFee =(amount, accountType) -> {
                double rate = 0;
                switch (accountType.toLowerCase()) {
                    case "savings":
                        rate = 0.01;
                        break;
                    case "current":
                        rate = 0.02;
                        break;
                    case "premium":
                        rate = 0.005;
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid account type");
                }
                return amount * rate;
            };

        System.out.println(calculateFee.apply(10000.0, "Savings"));
        System.out.println(calculateFee.apply(10000.0, "Current"));
        System.out.println(calculateFee.apply(10000.0, "Premium"));
    }
}