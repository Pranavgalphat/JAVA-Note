package Strings_10;

public class SubString_10 {
    static void main(String[] args) {
        String s = "pranavgalphat";
        System.out.println(s.substring(0));// to print full Substring
        System.out.println(s.substring(1,6)); // 1 to 5 leter
        System.out.println(s.substring(7,s.length()-1)); // 7 to n-1
    }
}