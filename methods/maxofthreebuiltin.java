package methods;

import java.util.Scanner;

public class maxofthreebuiltin {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        System.out.print("Enter second number : ");
        int b = sc.nextInt();
        System.out.print("Enter third number : ");
        int c = sc.nextInt();
        System.out.print("Enter four number : ");
        int d = sc.nextInt();
        System.out.println("max number is : " +Math.max(Math.max(a,b),Math.max(c,d)));
    }
}
