package Recursion_12;

import java.util.Scanner;

public class A_raiseToPowerB_6 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base : ");
        int a = sc.nextInt();
        System.out.print("Enter the power : ");
        int b = sc.nextInt();
        System.out.println(a+" raised to the power "+b+" is "+pow(a,b));

    }
    static int pow (int a,int b ){
//        if(b==0) return 1;
//        return a*=(pow(a,b-1));
        if(b==0) return 1;
        int call = pow(a,b/2);
        if(b%2==0) return call*call;
        else  return a*call*call;
    }
}
