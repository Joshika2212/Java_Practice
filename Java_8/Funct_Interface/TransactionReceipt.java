/*
Problem statement:
A banking application maintains customer transaction records.
For every transaction, print:
- Transaction ID.
- Customer name.
- Transaction amount.
- Transaction status.
If the transaction amount exceeds ₹50,000, display "High Value Transaction".
*/
import java.util.*;
import java.util.function.*;

class Transaction {
    int id;
    String customer;
    double amount;
    String status;

    Transaction(int id, String customer,
                double amount, String status) {
        this.id = id;
        this.customer = customer;
        this.amount = amount;
        this.status = status;
    }
}

public class TransactionReceipt {
    public static void main(String[] args) {
        ArrayList<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(1, "Rahul", 25000, "Success"));
        transactions.add(new Transaction(2, "Priya", 75000, "Success"));
        transactions.add(new Transaction(3, "Anu", 10000, "Failed"));
        Consumer<Transaction> printReceipt = t -> {
            System.out.println("Transaction ID: " + t.id);
            System.out.println("Customer: " + t.customer);
            System.out.println("Amount: " + t.amount);
            System.out.println("Status: " + t.status);

            if (t.amount > 50000) {
                System.out.println("High Value Transaction");
            }
        };
        transactions.forEach(printReceipt);
    }
}

