package JAVA_8;
import java.util.ArrayList;

// lambda function learning class
interface Demo {
    void show();
}
public class Lambda {
    public static void main(String[] args) {

        Demo d = () -> System.out.println("Hello Java");
        d.show();

        ArrayList<Integer> l=new ArrayList<>();
        l.add(5);
        l.add(6);
        l.add(8);

        l.stream()
            .filter(n->n%2==0)
            .forEach(System.out::println);
    }
}
