package Problem_solving;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String str=sc.nextLine();

//        System.out.println(isAnagram(s,str));
        System.out.println(CheckAnagram(s,str));

    }

    private static boolean CheckAnagram(String s, String str) {
        if(s.length()!=str.length()) return false;

        int freq[]=new int[26];
        for(int i=0;i<s.length();i++) {
            freq[s.charAt(i) - 'a']++;
        }
        for(int i=0;i<str.length();i++) {
            freq[str.charAt(i) - 'a']--;
        }
        for(int i=0;i<freq.length;i++) {
            if(freq[i]!=0) return false;
        }
        return true;

    }

    private static boolean isAnagram(String s, String str) {
        if(s.length()!=str.length()) return false;
        char[] char1=s.toCharArray();
        char[] char2=str.toCharArray();

        Arrays.sort(char1);
        Arrays.sort(char2);

        return Arrays.equals(char1,char2);

    }
}
