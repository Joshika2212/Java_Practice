
interface A {

    default void display() {
        System.out.println("Default method from A");
    }

    static void show() {
        System.out.println("Static method from A");
    }
}

interface B {

    default void display() {
        System.out.println("Default method from B");
    }

    static void show() {
        System.out.println("Static method from B");
    }
}

class Parent implements A {
    public void display() {
    System.out.println("Overridden in Parent");
}
}

class Child implements A, B {

    public void display() {
        A.super.display();
        B.super.display();
        System.out.println("Overridden in Child");
    }
}

public class InterfaceMethods {

    public static void main(String[] args) {

        // 1. Inheriting default method
        Parent p = new Parent();
        p.display();

        // 2. Resolving multiple inheritance conflict
        Child c = new Child();
        c.display();

        // 3. Calling static methods
        A.show();
        B.show();
    }
}
