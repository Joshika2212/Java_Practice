/*
Scenario: You're developing a calculator for a financial application. It should support multiple mathematical operations using a single custom functional interface.
Requirements
1. Create a functional interface named Calculator.
2. It should contain one abstract method:
   int calculate(int a, int b);
3. Use lambda expressions to implement these operations:
   - Addition
   - Subtraction
   - Multiplication
   - Division
   - Modulus
4. Pass different lambda expressions to the same interface.
5. Display the result of each operation.
*/
import java.util.*;
@FunctionalInterface
interface Calculator {
    double calculate(double a, double b);
}

public class CalculatorTest {
    public static void main(String[] args) {

        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;
        Calculator divide = (a, b) -> a / b;

        System.out.println("Addition: " + add.calculate(20, 10));
        System.out.println("Subtraction: " + subtract.calculate(20, 10));
        System.out.println("Multiplication: " + multiply.calculate(20, 10));
        System.out.println("Division: " + divide.calculate(20, 10));
    }
}
