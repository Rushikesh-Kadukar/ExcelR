package JAVA_8;

interface Demo {
    void show();
}
public class Lambda {
    public static void main(String[] args) {

        Demo d = () -> System.out.println("Hello Java");

        d.show();
    }
}