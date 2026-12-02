package loop;

import java.util.Scanner;

public class sumofn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        int n = sc.nextInt();
        int sum =0;
//        for (int i = n; i>0 ; i--) {
        while(n!=0){
            sum += (n%10);
            n/=10;
        }
        System.out.print("sum is ");
        System.out.print((sum>0) ? sum :-sum);
    }
}