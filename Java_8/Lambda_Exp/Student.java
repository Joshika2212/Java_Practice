
public class Student {
    int reg;
    String name;
    double marks;
    String department;

    Student(int reg, String name, double marks, String department) {
        this.reg = reg;
        this.name = name;
        this.marks = marks;
        this.department = department;
    }
    public double getMarks() {
        return marks;
    }
    public String getName() {
        return name;
    }
    public int getReg() {
        return reg;
    }
}
