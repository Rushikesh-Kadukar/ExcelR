package Problem_solving;
//Write a program to convert the first character of every word in a sentence to
//uppercase.

import java.util.Scanner;

public class FirstChar_Uppercase {
    public static String ConvertToUpper(String s){
        s=s.trim();
        char[] chars=s.toCharArray();

        for(int i=0;i<chars.length;i++) {
            char ch = chars[i];

            if (i == 0) {
                chars[i]=Character.toUpperCase(ch);
            }
            if (chars[i] == ' ') {
                chars[i+1]=Character.toUpperCase(chars[i+1]);
            }
        }
        return new String(chars);


    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.print(ConvertToUpper(str));

    }
}
