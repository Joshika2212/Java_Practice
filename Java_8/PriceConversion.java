
import java.util.function.*;

public class PriceConversion {
    public static void main(String[] args) {

        Function<Double, Double> convert =
            rupees -> rupees / 90;

        double price = 9000;

        System.out.println("Price in USD: $" + convert.apply(price));
    }
}
