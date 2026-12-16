import java.util.*;

public class CountNames {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Arun", "Anu", "Priya", "Ajay", "Rahul");

        long count = names.stream()
            .filter(n -> n.startsWith("A"))
            .count();

        System.out.println("Count: " + count);
    }
}
