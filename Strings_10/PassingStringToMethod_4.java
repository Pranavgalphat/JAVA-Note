package Strings_10;

public class PassingStringToMethod_4 {
    static void change(String s) {
        s = "galphat";
    }
    static void main(String[] args) {
      String s = "pranav";
        System.out.println(s);
        change(s);
        System.out.println(s);
    }
}
