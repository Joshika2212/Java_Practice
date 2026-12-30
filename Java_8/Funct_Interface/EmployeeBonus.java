/*
Problem statement:
An organization wants to calculate employee bonuses using different bonus policies.
Create a custom functional interface called BonusCalculator.
It should accept an employee's salary and experience and return the bonus amount.
Implement three different policies:
1. Employees with more than 5 years of experience receive a 20% bonus.
2. Employees with 3–5 years of experience receive a 10% bonus.
3. Employees with less than 3 years of experience receive a 5% bonus.
*/
@FunctionalInterface
interface BonusCalculator {
    double calculateBonus(double salary, int experience);
}

public class EmployeeBonus {
    public static void main(String[] args) {
        BonusCalculator sBonus = (salary, experience) -> experience > 5 ? salary * 0.20 : 0;
        BonusCalculator mBonus = (salary, experience) ->
        experience >= 3 && experience <= 5 ? salary * 0.10 : 0;
        BonusCalculator jBonus = (salary, experience) ->
        experience < 3 ? salary * 0.05 : 0;

        double salary = 50000;
        int experience = 4;

        System.out.println("Senior Bonus: " +sBonus.calculateBonus(salary, experience));
        System.out.println("Mid-Level Bonus: " +mBonus.calculateBonus(salary, experience));
        System.out.println("Junior Bonus: " +jBonus.calculateBonus(salary, experience));
    }
}