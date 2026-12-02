package Recursion_12;

import java.util.Scanner;

public class Decreasing_Increasing_4 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print(n);
    }
    static void print (int n){
        if(n==0) return;
       if(n!=1)System.out.print(n+" ");
        print(n-1);
        System.out.print(n+" ");
    }
}
