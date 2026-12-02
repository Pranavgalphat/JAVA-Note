package loop;

import java.util.Scanner;

public class printnto1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any value : ");
        int n = sc.nextInt();
        for (int i = n; i>=1 ; i--) {
            System.out.print(i+" ");
        }
    }
}
