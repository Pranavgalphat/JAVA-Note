package Strings_10;

public class BuiltInMethod_5 {
    static void main(String[] args) {
        String s = "Pranav galphat";

        // this is used for print index of first a
        System.out.println(s.indexOf('a'));

        // this is used to find the last index
        System.out.println(s.lastIndexOf("a"));

        // this is used to write the upper case of any word
        System.out.println(s.toUpperCase());

        // contains
        System.out.println(s.contains("alphat")); // true

        if(s.contains("ranav")) System.out.println("galphat");

        // startswith
        System.out.println(s.startsWith("pra"));//this is used for checking the word start
        s = s.toLowerCase();
        System.out.println(s);

        // this is used for covert string into integer
        String str = "23456789";
        System.out.println(str);
        int n = Integer.parseInt(str);
        System.out.print(n+1);
    }
}
