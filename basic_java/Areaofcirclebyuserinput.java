package basic_java;

import java.util.Scanner;

public class Areaofcirclebyuserinput {
    public static void main(String [] args){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter any value : ");
        double r = sc.nextInt();
        double a = 3.141592*r*r;
        System.out.print("Area of circle is : ");
        System.out.println(a);
    }
}