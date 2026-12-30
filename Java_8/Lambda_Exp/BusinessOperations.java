import java.util.*;
@FunctionalInterface
interface BusinessOperation {
    double process(double amount);
}

public class BusinessOperations {
    public static void main(String[] args) {
        double amount = 1000;
        BusinessOperation discount = a -> a - (a * 0.10);
        BusinessOperation gst = a -> a + (a * 0.18);
        BusinessOperation serviceCharge = a -> a + 100;
        BusinessOperation loyaltyDiscount = a -> a - 200;

        System.out.println("Original Amount: " + amount);
        System.out.println("After 10% Discount: "+ discount.process(amount));
        System.out.println("After 18% GST: "+ gst.process(amount));
        System.out.println("After Service Charge: "+ serviceCharge.process(amount));
        System.out.println("After Loyalty Discount: "+ loyaltyDiscount.process(amount));
    }
}