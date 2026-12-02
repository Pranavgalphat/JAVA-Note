package loop;

import java.util.Scanner;

public class araisetob {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        int a = sc.nextInt();
        System.out.print("Enter the power : ");
        int b = sc.nextInt();
        int c = 1;
        for (int i = 1; i <= b; i++) {
            c *= a;
        }
        System.out.println(a + " raised to the power "+b+" is "+c);
    }
}