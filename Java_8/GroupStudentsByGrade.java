import java.util.*;
import java.util.stream.*;

public class GroupStudentsByGrade {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Arun", "Priya", "Rahul", "Sneha");
        List<String> grades = Arrays.asList("A", "B", "A", "B");

        Map<String, List<String>> result =
            IntStream.range(0, names.size())
                .boxed()
                .collect(Collectors.groupingBy(
                    i -> grades.get(i),
                    Collectors.mapping(i -> names.get(i), Collectors.toList())
                ));

        System.out.println(result);
    }
}