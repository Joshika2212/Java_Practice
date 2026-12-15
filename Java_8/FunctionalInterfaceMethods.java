
import java.util.function.*;

public class FunctionalInterfaceMethods {

    public static void main(String[] args) {

        // Predicate: and()
        Predicate<Integer> p1 = n -> n > 10;
        Predicate<Integer> p2 = n -> n < 50;

        System.out.println(p1.and(p2).test(25));

        // Predicate: or()
        System.out.println(p1.or(p2).test(5));

        // Predicate: negate()
        System.out.println(p1.negate().test(5));

        // Function: andThen()
        Function<Integer, Integer> f1 = n -> n + 10;
        Function<Integer, Integer> f2 = n -> n * 2;

        System.out.println(f1.andThen(f2).apply(5));

        // Function: compose()
        System.out.println(f1.compose(f2).apply(5));

        // Consumer: andThen()
        Consumer<String> c1 = s -> System.out.println(s.toUpperCase());
        Consumer<String> c2 = s -> System.out.println(s.length());

        c1.andThen(c2).accept("java");
    }
}
