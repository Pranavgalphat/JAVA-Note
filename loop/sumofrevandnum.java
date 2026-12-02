package loop;

import java.util.Scanner;

public class sumofrevandnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        int n = sc.nextInt();
        int num = n;
        int r = 0;
        while (n!=0){
            r*=10;
            r+=(n%10);
            n/=10;
        }
        System.out.println("reverse is  "+r);
        System.out.println("number is "+num);
        System.out.println("sum of number and its reverse is "+(r+num));
    }
}
