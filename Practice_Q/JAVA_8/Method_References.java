package JAVA_8;

import java.util.*;

public class Method_References {
    public static void main(String[] args) {

        List<String> names = Arrays.asList(
                "Rahul", "Amit", "Rohit"
        );

        // Lambda
        names.forEach(n -> System.out.println(n));

        // Method Reference
        names.forEach(System.out::println);
    }
}