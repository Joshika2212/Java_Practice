import java.util.function.*;

public class FunctionChain {
    public static void main(String[] args){
        Function<String,String> trim = s -> s.trim();
        Function<String,String> upper = s -> s.toUpperCase();
    }
}
