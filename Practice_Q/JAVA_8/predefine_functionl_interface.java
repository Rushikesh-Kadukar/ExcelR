package JAVA_8;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class predefine_functionl_interface {
    public static void main(String[] args) {
        //1. Predicate – Check condition
        Predicate<Integer> p = n -> n > 10;
        System.out.println(p.test(5)); // true

        // 2. Function – Convert input into output
        Function<Integer, Integer> f = n -> n * n;
        System.out.println(f.apply(5)); // 25

        // 3. Consumer – Accept input, perform operation
        Consumer<String> c = s -> System.out.println(s);
        c.accept("Hello Java");

        //4. Supplier – Supply a value
        Supplier<String> s = () -> "rk";
        System.out.println(s.get());
    }
}
