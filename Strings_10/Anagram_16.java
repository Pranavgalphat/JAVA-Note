package Strings_10;

import java.util.Arrays;

public class Anagram_16 {
    public static boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        char [] arr1 = s.toCharArray();
        char [] arr2 = t.toCharArray();       
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        for(int i = 0; i<arr1.length; i++){
            if(arr1[i]!=arr2[i]) return false;
        }
        return true;
    }
    static void main(String[] args) {
       String s1 = "anagram", s2 = "nagaram";
        System.out.println(isAnagram(s1,s2));
    }
}
