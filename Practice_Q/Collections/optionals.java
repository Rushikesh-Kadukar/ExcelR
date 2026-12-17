package Collections;

import java.util.Optional;

public class optionals {
    public static void main(String[] args) {
        String s=null;

        Optional<String> o=Optional.ofNullable(s);
        System.out.println(o);
//        System.out.println(o.get());
        System.out.println(o.isPresent());

        if(o.isPresent()){
            System.out.println(o.get());
        }
        else{
            String ans=o.orElse("value not found");
            System.out.println(ans);
        }
    }
}
