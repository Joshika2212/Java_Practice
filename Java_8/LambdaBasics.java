
import java.util.*;

interface Message {
    void display();
}

interface Square {
    int calculate(int n);
}

interface Calculator {
    int calculate(int a, int b);
}

public class LambdaBasics {

    public static void main(String[] args) {

        // 1. Anonymous inner class
        Message m1 = new Message() {
            public void display() {
                System.out.println("Hello from Anonymous Class");
            }
        };

        m1.display();

        // 2. Lambda with no parameters
        Message m2 = () -> System.out.println("Hello from Lambda");
        m2.display();

        // 3. Lambda with single parameter
        Square s = n -> n * n;
        System.out.println("Square: " + s.calculate(5));

        // 4. Lambda with multiple parameters
        Calculator c = (a, b) -> a + b;
        System.out.println("Sum: " + c.calculate(10, 20));

        // 5. Lambda with multiple statements
        Calculator c2 = (a, b) -> {
            int sum = a + b;
            System.out.println("Calculating sum");
            return sum;
        };

        System.out.println("Result: " + c2.calculate(15, 25));

        // 6. Lambda with collections
        List<String> names = Arrays.asList("Arun", "Bala", "Chitra", "David");

        names.forEach(name -> System.out.println(name));

        // 7. Sorting using lambda
        List<Integer> numbers = Arrays.asList(50, 10, 40, 20, 30);

        numbers.sort((a, b) -> a - b);

        System.out.println("Sorted: " + numbers);
    }
}
