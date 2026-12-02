package basic_java;

import java.util.Scanner;

public class sumoftwonumber {
    public static void main(String[] args){
        System.out.println("Sum of two number ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number : ");
        double x = sc.nextDouble();
        System.out.println("Enter the second number : ");
        double y =sc.nextDouble();
        double sum = x+y;
        System.out.println(" sum of two number is : ");
        System.out.println(sum);
    }
}
