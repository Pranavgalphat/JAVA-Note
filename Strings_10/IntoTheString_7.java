package Strings_10;

import java.util.Scanner;

public class IntoTheString_7 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter anything : ");
        int n = sc.nextInt();

//        String s = "";
//        s =s + n;
        String s = Integer.toString(n);
        System.out.println(s);
    }
}