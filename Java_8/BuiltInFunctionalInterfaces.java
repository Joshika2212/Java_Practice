
import java.util.function.*;

public class BuiltInFunctionalInterfaces {

    public static void main(String[] args) {

        // 1. Predicate
        Predicate<Integer> p = n -> n > 18;
        System.out.println("Eligible: " + p.test(20));

        // 2. Function
        Function<Integer, Integer> f = n -> n * n;
        System.out.println("Square: " + f.apply(5));

        // 3. Consumer
        Consumer<String> c = name -> System.out.println("Hello " + name);
        c.accept("Arun");

        // 4. Supplier
        Supplier<Double> s = () -> Math.random();
        System.out.println("Random: " + s.get());

        // 5. BiPredicate
        BiPredicate<Integer, Integer> bp = (a, b) -> a > b;
        System.out.println("Greater: " + bp.test(20, 10));

        // 6. BiFunction
        BiFunction<Integer, Integer, Integer> bf = (a, b) -> a + b;
        System.out.println("Sum: " + bf.apply(10, 20));

        // 7. BiConsumer
        BiConsumer<String, Integer> bc =
                (name, age) -> System.out.println(name + " " + age);

        bc.accept("Ravi", 21);

        // 8. UnaryOperator
        UnaryOperator<Integer> u = n -> n * 2;
        System.out.println("Double: " + u.apply(10));

        // 9. BinaryOperator
        BinaryOperator<Integer> bo = (a, b) -> a * b;
        System.out.println("Product: " + bo.apply(5, 4));
    }
}
