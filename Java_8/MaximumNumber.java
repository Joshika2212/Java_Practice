import java.util.*;

public class MaximumNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(45, 12, 89, 34, 67);

        numbers.stream()
            .max(Integer::compareTo)
            .ifPresent(System.out::println);
    }
}