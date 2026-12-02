package loop;

import java.util.Scanner;

public class printn {
    static void main(String[] args) {

        Scanner sc =new Scanner(System.in);
        System.out.print("Enter any number : ");
        int n = sc.nextInt();
        int a =n;
        for (int i = 1; i <=n ; i++) {
            System.out.println(i+" ");
            System.out.println(a+" ");
            a-=1;
        }
    }
}
