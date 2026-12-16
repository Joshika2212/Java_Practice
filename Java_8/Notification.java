
import java.util.function.*;

public class Notification {
    public static void main(String[] args) {

        Consumer<String> notification = name ->
            System.out.println("Dear " + name +
                ", your order has been placed successfully.");

        notification.accept("Priya");
        notification.accept("Arun");
    }
}
