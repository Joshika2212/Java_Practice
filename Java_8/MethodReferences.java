
import java.util.*;
import java.util.function.*;

class Display {

    static void show(String message) {
        System.out.println(message);
    }

    void print(String message) {
        System.out.println("Instance: " + message);
    }

    Display() {
        System.out.println("Object created");
    }
}

public class MethodReferences {

    public static void main(String[] args) {

        // 1. Static method reference
        Consumer<String> c1 = Display::show;
        c1.accept("Hello Java");

        // 2. Instance method reference
        Display d = new Display();
        Consumer<String> c2 = d::print;
        c2.accept("Welcome");

        // 3. Arbitrary object instance method reference
        Function<String, String> f = String::toUpperCase;
        System.out.println(f.apply("java"));

        // 4. Constructor reference
        Supplier<Display> s = Display::new;
        Display obj = s.get();

        // 5. Lambda expression vs method reference
        List<String> names = Arrays.asList("Ravi", "Arun", "Bala");

        names.forEach(name -> System.out.println(name));

        names.forEach(System.out::println);
    }
}
