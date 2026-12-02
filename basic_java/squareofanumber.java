package basic_java;

import java.util.Scanner;

public class squareofanumber {
    static void main(String[] args) {
        System.out.println(" square of a number : ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number :");
        int x = sc.nextInt();
        int s = x*x;
        System.out.println(s);
    }
}
