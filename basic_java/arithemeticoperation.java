package basic_java;

import java.util.Scanner;

public class arithemeticoperation {
    static void main(String[] args) {
        Scanner sc1 =new Scanner(System.in);
        System.out.println("Enter first value : ");
        int x = sc1.nextInt();
        System.out.println("Enter second value : ");
        Scanner sc2  =new Scanner(System.in);
        int y = sc2.nextInt();
        System.out.println(" sum is ");
        System.out.println(x+y);
        System.out.println("substraction is ");
        System.out.println(x-y);
        System.out.println("multiply is ");
        System.out.println(x*y);
        System.out.println("divide is ");
        System.out.println(x/y);
    }
}