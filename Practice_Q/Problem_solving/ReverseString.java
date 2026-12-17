package Problem_solving;

import java.util.Arrays;

public class ReverseString {
    public static void main(String []args){
        String s="rushikesh";

//        StringBuilder sb=new StringBuilder(s);
//        System.out.println(sb.reverse());   // Method - 1

        char chars[]=s.toCharArray();    // method-2

        int i=0;
        int j=chars.length-1;

        while(i<j){
            char temp=chars[i];
            chars[i]=chars[j];
            chars[j]=temp;
            i++;
            j--;
        }
        System.out.println(Arrays.toString(chars));
    }
}
