
@FunctionalInterface
interface Employee {

    void work();

    default void showDepartment() {
        System.out.println("Software Development");
    }

    default void showRole() {
        System.out.println("Java Developer");
    }

    static void company() {
        System.out.println("ABC Technologies");
    }

    static void location() {
        System.out.println("Chennai");
    }
}

public class FunctionalInterfaceDemo {

    public static void main(String[] args) {

        Employee e = () -> System.out.println("Employee is working");

        e.work();

        e.showDepartment();
        e.showRole();

        Employee.company();
        Employee.location();
    }
}
