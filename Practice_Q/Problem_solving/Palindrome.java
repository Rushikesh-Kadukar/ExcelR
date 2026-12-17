package Problem_solving;

import java.util.Scanner;

public class Palindrome {
    public static String CheckPalindrome(String s) {
        int i=0;
        int j=s.length()-1;

        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return "Not Palindrome";
            }
            i++;
            j--;
        }
        return "Palindrome";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        System.out.println(CheckPalindrome(s));

    }
}
