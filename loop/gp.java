package loop;

import java.sql.SQLOutput;
import java.util.Scanner;

public class gp {
    static void main(String[] args) {
        System.out.println("Gp 1 2 4 8 ....");
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the first value : ");
        int a = sc.nextInt();
        System.out.print("Enter the r :");
        int r = sc.nextInt();
        System.out.print("Enter the how many tream print ");
        int n = sc.nextInt();
        for (int i = 1; i <=n ; i++) {
            System.out.println(a+" " );
            a*=r;
        }
    }
}