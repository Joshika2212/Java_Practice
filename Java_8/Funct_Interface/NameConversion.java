import java.util.function.Function;

public class NameConversion {
    public static void main(String[] args) {

        Function<String, String> convert = name -> name.toUpperCase();

        System.out.println(convert.apply("jo"));
        System.out.println(convert.apply("kutty"));
    }
}