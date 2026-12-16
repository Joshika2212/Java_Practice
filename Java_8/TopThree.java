import java.util.*;

public class TopThree {
    public static void main(String[] args) {
        List<Integer> marks = Arrays.asList(75, 90, 65, 85, 95, 80);

        marks.stream()
            .sorted(Comparator.reverseOrder())
            .limit(3)
            .forEach(System.out::println);
    }
}