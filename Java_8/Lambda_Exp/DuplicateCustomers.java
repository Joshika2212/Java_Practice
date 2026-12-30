/*
Scenario: You are developing a customer management system. The system receives customer names from multiple registrations, and some customers may appear more than once.
Your task is to remove duplicate names while preserving the original insertion order.
Input
List<String> customers = Arrays.asList("Rahul", "Anu", "Priya", "Rahul","Kiran", "Anu", "Meena", "Priya","Arjun", "Kiran");

Requirements
1. Remove duplicate names.
2. Preserve the order in which each name first appeared.
3. Store the result in a new list.
4. Do not modify the original list.
*/
import java.util.*;
public class DuplicateCustomers {
    public static void main(String[] args){
        List<String> customers = Arrays.asList("Rahul", "Anu", "Priya", "Rahul","Kiran", "Anu", "Meena", "Priya","Arjun", "Kiran");
        List<String> unduplicated = new ArrayList<>();
        for(String s : customers){
            if(!unduplicated.contains(s)) unduplicated.add(s);
        }
        System.out.println(unduplicated);
        /*
        List<String> unduplicated = customers.stream().distinct().collect(Collectors.toList());
        */
    }
}
