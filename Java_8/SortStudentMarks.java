import java.util.*;

public class SortMarks {
    public static void main(String[] args) {
        List<Integer> marks = Arrays.asList(75, 90, 65, 85, 95);

        marks.stream()
            .sorted(Comparator.reverseOrder())
            .forEach(System.out::println);
    }
}