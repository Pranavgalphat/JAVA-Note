package loop;

import java.util.Scanner;

public class arithmetic {
    static void main(String[] args) {
        System.out.println("Ap 2 5 8 11 ......");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value : ");
        int n =sc.nextInt();
        for (int i = 2; i <= 3*n-1 ; i=i+3) {
            System.out.print(i+" ");
        }
    }
}
