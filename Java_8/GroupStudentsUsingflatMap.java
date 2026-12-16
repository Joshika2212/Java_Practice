import java.util.*;
import java.util.stream.*;

public class GroupStudents {
    public static void main(String[] args) {
        Map<String, List<String>> students = new HashMap<>();

        students.put("A", Arrays.asList("Arun", "Priya"));
        students.put("B", Arrays.asList("Rahul", "Sneha"));

        students.values().stream()
            .flatMap(List::stream)
            .forEach(System.out::println);
    }
}
