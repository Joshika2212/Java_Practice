/*
Problem statement:
An online shopping platform provides special offers.
A product qualifies for the offer if:
- Its price is above ₹1,000 AND its rating is above 4.0.
- OR its discount percentage is above 40%.
However, discontinued products must always be excluded.
*/
import java.util.*;
import java.util.function.*;

class Product {
    String name;
    double price;
    double rating;
    int discount;
    boolean discontinued;

    Product(String name, double price, double rating,
            int discount, boolean discontinued) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.discount = discount;
        this.discontinued = discontinued;
    }
}

public class ProductOffers {
    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 50000, 4.5, 20, false));
        products.add(new Product("Phone", 20000, 4.2, 45, false));
        products.add(new Product("Watch", 3000, 3.5, 50, false));
        products.add(new Product("Camera", 40000, 4.8, 15, true));
        products.add(new Product("Headphones", 1500, 4.5, 10, false));

        Predicate<Product> priceRating = p -> p.price > 1000 && p.rating > 4.0;

        Predicate<Product> highDiscount = p -> p.discount > 40;

        Predicate<Product> available = p -> !p.discontinued;

        Predicate<Product> offerEligible = priceRating.or(highDiscount).and(available);

        products.stream().filter(offerEligible).forEach(p -> System.out.println(p.name));
    }
}