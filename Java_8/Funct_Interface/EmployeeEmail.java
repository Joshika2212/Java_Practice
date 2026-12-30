/*
Problem statement:
A company wants to automatically generate email addresses for its employees.
The email format should be:
firstname.lastname@company.com
*/
import java.util.*;
import java.util.function.*;

public class EmployeeEmail {
    public static void main(String[] args) {

        ArrayList<String> employees = new ArrayList<>();

        employees.add("Rahul Sharma");
        employees.add("Priya Kumar");
        employees.add("Anu Raj");
        employees.add("Kiran Kumar");

        Function<String, String> generateEmail = name -> name.trim()
        .toLowerCase().replace(" ", ".") + "@company.com";

        employees.stream().map(generateEmail).forEach(System.out::println);
    }
}