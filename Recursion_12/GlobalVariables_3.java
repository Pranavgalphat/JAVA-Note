package Recursion_12;

public class GlobalVariables_3 {
    static int x = 10;
    static void main(String[] args) {
        fun();
        System.out.println(x);
        int x = 20;
        System.out.println(x);
        x = 30;
        System.out.println(x);
    }
    static void fun() {
        System.out.println(x);
       x=50;
    }
}
