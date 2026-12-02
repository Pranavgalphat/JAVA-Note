package ifelse;

import java.util.Scanner;

public class quadrant {
    public static void main(String[] args) {
        System.out.println("find the quadrant ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the x-axis value : ");
        int x = sc.nextInt();
        System.out.print("Enter the x-axis value : ");
        int y = sc.nextInt();
        if (x > 0 && y > 0) {
            System.out.println("1st quadrant ");
        } else if (x < 0 && y > 0) {
            System.out.println("2nd quadrant ");
        } else if (x == 0 && y == 0) {
            System.out.println(" Origin ");
        } else if (x > 0 && y < 0) {
            System.out.println("4th quadrant ");
        } else {
            System.out.println("3rd quadrant ");
        }
    }
}