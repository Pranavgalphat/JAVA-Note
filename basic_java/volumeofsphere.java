package basic_java;

import java.util.Scanner;

public class volumeofsphere {
    static void main(String[] args) {
        System.out.println("Volume of a sphere  : ");
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        double v = 1.33333333*3.14159265*r*r*r;
        System.out.println(v);
    }
}
