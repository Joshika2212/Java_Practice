
@FunctionalInterface
interface ResultChecker {
    String check(int mark);
}

public class StudentResultManager {
    public static void main(String[] args) {

        ResultChecker r = mark -> {
            if (mark >= 50)
                return "PASS";
            else
                return "FAIL";
        };

        System.out.println(r.check(75));
        System.out.println(r.check(35));
    }
}
