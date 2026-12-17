package JAVA_8;

import java.util.*;
import java.util.stream.*;

public class StreamDemo {

    public static void main(String[] args) {
        Stream<Integer> s = Stream.of(1, 2, 3);  //stream creation
        s.forEach(n-> System.out.println(n));


        List<Integer> nums = Arrays.asList(
                10, 20, 15, 10, 30, 25, 20, 40
        );

        // 1. Original List
        System.out.println("Original List: " + nums);

        // 2. filter() - Get numbers greater than 15
        System.out.println("\nFilter:");
        nums.stream()
                .filter(n -> n%2!=0)
                .forEach(System.out::println);

        // 3. map() - Square each number   (no of input = no of output)
        System.out.println("\nMap:");
        nums.stream()
                .map(n -> n * n)
                .forEach(n-> System.out.println(n));

        // 4. sorted() - Sort ascending
        System.out.println("\nSorted:");
        nums.stream()
                .sorted()
                .forEach(System.out::println);

        // 5. distinct() - Remove duplicates
        System.out.println("\nDistinct:");
        nums.stream()
                .distinct()
                .forEach(System.out::println);

        // 6. count() - Count numbers greater than 15
        long count = nums.stream()
                .filter(n -> n > 15)
                .count();

        System.out.println("\nCount: " + count);

        // 7. collect() - Store even numbers in new List
        List<Integer> result = nums.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("\nCollected List: " + result);

        // 8. Combining multiple methods
        List<Integer> finalResult = nums.stream()
                .distinct()
                .filter(n -> n > 15)
                .map(n -> n * 2)
                .sorted()
                .collect(Collectors.toList());

        System.out.println("\nFinal Result: " + finalResult);
    }
}
