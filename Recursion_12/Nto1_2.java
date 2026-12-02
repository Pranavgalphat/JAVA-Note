package Recursion_12;

import java.util.Scanner;

public class Nto1_2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter 1 to print N to 1.\n Enter 2 to print 1 to N: ");
        int p = sc.nextInt();
            System.out.print("Enter any number : ");
            int n = sc.nextInt();
            if(p==1) {
                printNto0(n);
            } else if(p==2) {
                print0ToN(0,n);
            } else{
            System.out.println("rough Enter try again 🙁🙁🙁🙁🙁🙁");
        }
    }

    static void printNto0(int n) {
        if(n==0) return;
        System.out.println(n);
        printNto0(n-1);
    }

    static void print0ToN(int x,int n) {
        if(x>n) return;
        System.out.println(x);
        print0ToN((x+1),n);
    }
}
