/*
Scenario: University Student Ranking System
A university wants to rank students based on their academic performance.

Each student has:
- Register number
- Name
- Marks
- Department
Requirements:
1. Sort students by marks in descending order.
2. If marks are equal, sort by name alphabetically.
3. If marks and names are equal, sort by register number in ascending order.
4. Students who are absent (marks = -1) must appear at the end.
*/
import java.util.*;
public class StudentSorting {
    public static void main(String[] args){
        List<Student> students = new ArrayList<>();

        students.add(new Student(108, "Rahul", 85, "CSE"));
        students.add(new Student(103, "Anu", 92, "IT"));
        students.add(new Student(105, "Kiran", 85, "CSE"));
        students.add(new Student(101, "Priya", 76, "ECE"));
        students.add(new Student(107, "Anu", 92, "CSE"));
        students.add(new Student(102, "Rahul", 85, "IT"));
        students.add(new Student(110, "Meena", -1, "ECE"));
        students.add(new Student(104, "Anu", 76, "IT"));
        students.add(new Student(109, "Priya", -1, "CSE"));
        students.add(new Student(106, "Kiran", 92, "ECE"));

        List<Student> sorted = new ArrayList<>(students);
        sorted.sort((s1,s2) -> {
            int absent = Boolean.compare(s1.getMarks() == -1,s2.getMarks() == -1);
            if (absent != 0) return absent;
            int marksCompare = Double.compare(s2.getMarks(),s1.getMarks());
            if(marksCompare != 0) return marksCompare;
            int namesCompare = s1.getName().compareTo(s2.getName());
            if(namesCompare != 0) return namesCompare;
            return Integer.compare(s1.getReg(),s2.getReg());
        });
        sorted.forEach(s ->
            System.out.println(s.reg+" "+s.name+" "+s.marks+" "+s.department)
        );
    }
}
