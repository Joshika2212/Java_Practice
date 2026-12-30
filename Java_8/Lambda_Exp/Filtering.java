/*
Scenario: Financial Transaction Processing

A payment application stores transaction IDs:
List<Integer> transactions = Arrays.asList(101, 202, 303, 404, 505, 606, 707, 808, 0, -202, -303);


Your requirements:
1. Separate even and odd transaction IDs.
2. Ignore zero.
3. Separate positive even and negative even numbers.
4. Find odd transaction IDs that are greater than 300.
5. Preserve the original order in every resulting list.
*/
import java.util.*;
import java.util.stream.Collectors;
public class Filtering {
    public static void main(String[] args){
        List<Integer> transactions = Arrays.asList(101, 202, 303, 404, 505, 606, 707, 808, 0, -202, -303);
        List<Integer> even = transactions.stream().filter(n -> n % 2 == 0 && n != 0).collect(Collectors.toList());
        List<Integer> odd = transactions.stream().filter(n -> n % 2 != 0).collect(Collectors.toList());
        List<Integer> positive = even.stream().filter(n -> n > 0).collect(Collectors.toList());
        List<Integer> negative = even.stream().filter(n -> n < 0).collect(Collectors.toList());
        List<Integer> greater = odd.stream().filter(n -> n > 300).collect(Collectors.toList());
        System.out.println(transactions);
        System.out.println(even);
        System.out.println(odd);
        System.out.println(positive);
        System.out.println(negative);
        System.out.println(greater);
    }
}
