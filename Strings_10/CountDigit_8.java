package Strings_10;

import java.util.Scanner;

public class CountDigit_8 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER ANY NUMBER : ");
//        int n = sc.nextInt();
//        String s = ""+n;
//        System.out.println("TOTAL NUMBER OF DIGIT "+s.length());
        double n = sc.nextDouble();
        String s = ""+n;
        System.out.println("TOTAL NUMBER OF DIGIT "+s.length());
    }
}