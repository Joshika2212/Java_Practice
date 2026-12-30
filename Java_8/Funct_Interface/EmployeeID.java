/*
Problem statement:
An organization needs to generate employee IDs automatically whenever a new employee registers.
The IDs should follow the format:
EMP1001, EMP1002, EMP1003...
*/
import java.util.function.*;

public class EmployeeID {
    public static void main(String[] args) {

        int[] id = {1000};
        Supplier<String> generateID =() -> "EMP" + (++id[0]);//id[0]++ starts from EMP1000
        System.out.println(generateID.get());
        System.out.println(generateID.get());
        System.out.println(generateID.get());
        System.out.println(generateID.get());
    }
}