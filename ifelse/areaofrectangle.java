package ifelse;

import java.util.Scanner;

public class areaofrectangle {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the object  :");
        int l = sc.nextInt();
        System.out.print("Enter the breadth of the object  :");
        double b = sc.nextDouble();
        double a = l * b;
        System.out.println("Area of the rectangle is : " + a);
        double p = 2 * (l * b);
        System.out.println("perimeter of the rectangle : " + p);
        if (a > p) {
            System.out.println("the area of rectangle is greater then its perimeter");
        } else {
            System.out.println("the area of rectangle is then its perimeter ");
        }
    }
}