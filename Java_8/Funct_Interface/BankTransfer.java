/*
Problem statement:
A banking application needs to validate fund transfers.
A transfer is allowed if:
1. The sender's balance is greater than or equal to the transfer amount.
2. The transfer amount is greater than zero.
*/
import java.util.function.*;

public class BankTransfer {
    public static void main(String[] args) {
        BiPredicate<Double, Double> validateTransfer =
            (balance, amount) -> balance >= amount && amount > 0;

        double balance = 50000;

        double amount1 = 20000;
        double amount2 = 60000;
        double amount3 = -500;

        System.out.println(validateTransfer.test(balance, amount1));
        System.out.println(validateTransfer.test(balance, amount2));
        System.out.println(validateTransfer.test(balance, amount3));
    }
}