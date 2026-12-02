package Recursion_12;

import java.util.Scanner;

public class factorial_5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any Number : ");
        long  n = sc.nextInt();
       long fact = fact(n);
        System.out.println(fact);
    }
    static long fact(long n){
        if(n==0 || n==1) return 1;
        long fact = n*(fact(n-1));
        return fact;
    }
}
