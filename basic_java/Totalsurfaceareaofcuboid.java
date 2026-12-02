package basic_java;

import java.util.Scanner;

public class Totalsurfaceareaofcuboid {
   public static void main(String[] args) {
        System.out.println("total surface area of cuboid ");
        Scanner x = new Scanner(System.in);
       System.out.println(" Enter the length : ");
       double l = x.nextDouble();
        Scanner y = new Scanner(System.in);
       System.out.println("Enter the breadth : ");
       double b = y.nextDouble();
        Scanner z = new Scanner(System.in);
       System.out.println("Enter the height : ");
        double h = z.nextDouble();

        double totalsurface = 2*(l*b+b*h+h*l);
        System.out.println(totalsurface);
    }
}
