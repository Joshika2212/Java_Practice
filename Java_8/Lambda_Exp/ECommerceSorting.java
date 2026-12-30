/*
Scenario: E-commerce Sales Analysis

An online store records daily sales:
List<Integer> sales = Arrays.asList(1200, 4500, 2300, 7800, 5600, 7800, 900, 3200);

Requirements:
1. Find the highest sales value.
2. Find the lowest sales value.
3. Find the highest sales value excluding zero (assume zero may occur in the dataset).
4. Find the second-highest distinct sales value.
*/
import java.util.*;
public class ECommerceSorting {
    public static void main(String[] args){
        List<Integer> sales = Arrays.asList(1200, 4500, 2300, 7800, 5600, 7800, 900, 3200);
        Integer highest = sales.stream().max(Integer::compareTo).orElse(0);
        Integer lowest = sales.stream().min(Integer::compareTo).orElse(0);
        Integer highestNonZero = sales.stream().filter(n -> n != 0).max(Integer::compareTo).orElse(0);
        Integer secondHighest = sales.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);

        System.out.println("Highest Sales: " + highest);
        System.out.println("Lowest Sales: " + lowest);
        System.out.println("Highest Non-Zero Sales: " + highestNonZero);
        System.out.println("Second Highest Distinct Sales: " + secondHighest);
    }
}
