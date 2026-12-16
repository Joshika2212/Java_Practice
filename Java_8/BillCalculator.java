
@FunctionalInterface
interface BillCalculator {
    double calculate(double price, int quantity);
}

public class Main {
    public static void main(String[] args) {

        BillCalculator b = (price, quantity) -> price * quantity;

        double total = b.calculate(250, 3);

        System.out.println("Total Bill: Rs." + total);
    }
}
