package Problem_solving;

import org.w3c.dom.stylesheets.LinkStyle;

import java.util.*;

public class UniqueChar {
    private static List<Character> UniqueCharacter(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        ArrayList<Character> ans=new ArrayList<>();

        for(char key:map.keySet()){
            if(map.get(key)==1){
                ans.add(key);
            }
        }
        return ans;
    }
    private static Set<Character> UniqueCharacterSet(String s) {
        HashSet<Character> st=new HashSet<>();
        for(char ch:s.toCharArray()){
            if(!st.contains(ch)){
                st.add(ch);
            }
        }
        return st;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();

//        System.out.println(UniqueCharacter(s));
        System.out.println(UniqueCharacterSet(s));
    }


}
