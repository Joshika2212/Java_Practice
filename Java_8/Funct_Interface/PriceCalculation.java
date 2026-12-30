/*
Problem statement:
An e-commerce application calculates the final price of a product.
The calculation involves:
1. Adding 18% GST.
2. Applying a 10% discount to the GST-inclusive price.
3. Converting the final amount into a formatted string.
*/
import java.util.function.*;

public class PriceCalculation {
    public static void main(String[] args) {

        Function<Double, Double> addGST = price -> price + (price * 0.18);
        Function<Double, Double> discount = price -> price - (price * 0.10);
        Function<Double, String> format = price -> "Final Price: Rs." + String.format("%.2f", price);
        Function<Double, String> calculation = addGST.andThen(discount).andThen(format);
        System.out.println(calculation.apply(1000.0));
        Function<Double, Double> combined = discount.compose(addGST);
        System.out.println(combined.apply(1000.0));
    }
}