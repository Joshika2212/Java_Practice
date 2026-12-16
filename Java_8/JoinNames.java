import java.util.*;
import java.util.stream.*;

public class JoinNames {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Arun", "Priya", "Rahul", "Sneha");

        String result = names.stream()
            .collect(Collectors.joining(", "));

        System.out.println(result);
    }
}