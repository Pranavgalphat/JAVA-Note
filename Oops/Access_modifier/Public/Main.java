package Oops.Access_modifier.Public;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of A : ");
        int a = sc.nextInt();
        System.out.print("Enter the value of B : ");
        int b = sc.nextInt();
        Calculator cal = new Calculator();
        System.out.println("SUM OF TWO NUM "+cal.add(a,b));
    }
}