package ifelse;

import java.util.Scanner;

public class findgreatest {
    public static void main(String[] args) {
        System.out.println("Finding the greatest of them ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number :");
        int x = sc.nextInt();
        System.out.print("Enter the second number :");
        int y = sc.nextInt();
        System.out.print("Enter the third number :");
        int z = sc.nextInt();
        if (x>=y && x>=z){
            System.out.println("first nunber is greatest "+x);
        }else if(y>=x && y>=z){
            System.out.println("second number is greatest "+y);
        }else {
            System.out.println("third number is greatest "+z);
        }

    }
    }