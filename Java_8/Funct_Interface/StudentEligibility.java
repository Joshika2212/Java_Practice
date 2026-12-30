/*
Scenario: A college wants to automate its examination eligibility process.

Every student has a name, register number and mark. The college wants to identify students who have scored at least 40 marks in their internal assessment.
You need to develop a Java program using the Predicate functional interface to identify eligible students.
Requirements
1. Create a Student class with:
   - Register number
   - Student name
   - Internal marks
2. Create at least 6 student records using an ArrayList.
3. Create a Predicate<Student> to check whether a student's marks are greater than or equal to 40.
4. Use the Predicate to filter eligible students.
5. Display the register number, name and marks of eligible students.
6. Display the total number of eligible students.
*/
import java.util.*;
class Student{
    int reg;
    String name;
    double marks;

    Student(int reg,String name,double marks){
        this.reg = reg;
        this.name = name;
        this.marks = marks;
    }
}
public class StudentEligibility{
    public static void main(String[] main){
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "Arun", 85));
        students.add(new Student(102, "Priya", 40));
        students.add(new Student(103, "Kiran", 25));
        students.add(new Student(104, "Rahul", 65));
        students.add(new Student(105, "Divya", 32));
        students.add(new Student(106, "Meena", 92));

        Predicate<Student> p = (marks) -> marks> >= 40
    }
}