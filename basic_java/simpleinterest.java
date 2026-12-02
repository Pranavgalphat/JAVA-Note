package basic_java;

import java.util.Scanner;

public class simpleinterest {
    static void main(String[] args) {
        System.out.println(" Finding simple interest ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principle amount : ");
        double p = sc.nextDouble();
        System.out.println("Enter the rate of interest : ");
        double r = sc.nextDouble();
        System.out.println("Enter the time in year : ");
        double t = sc.nextDouble();
        double si = p*r*t/100;
        System.out.print("simple interest is ");
        System.out.println(si);
    }
}
