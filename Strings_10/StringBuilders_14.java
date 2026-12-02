package Strings_10;

public class StringBuilders_14 {
    static void main(String[] args) {
        StringBuilder s = new  StringBuilder();
        System.out.println("length of s is "+s.length()+" and capticity of s is "+s.capacity());
        s.append("pranav");
        System.out.println("length of s is "+s.length()+" and capticity of s is "+s.capacity());
        System.out.println(s);
        s.setCharAt(1,'g');
        System.out.println(s);
        s.setCharAt(1,'r');
        String t = s.toString();
        System.out.println(t);
    }
}