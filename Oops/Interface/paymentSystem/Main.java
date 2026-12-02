package Oops.Interface.paymentSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Payment p1 = new UPI();
        Payment p2 = new CreditCard();
        Payment p3 = new Cash();
        System.out.println("For UPI ....");
        System.out.print("Amount : ");
        double amount1 = sc.nextDouble();
        p1.pay(amount1);
        System.out.println("For CreditCard ....");
        System.out.print("Amount : ");
        double amount2 = sc.nextDouble();
        p2.pay(amount2);
        System.out.println("For Cash ....");
        System.out.print("Amount : ");
        double amount3 = sc.nextDouble();
        p3.pay(amount3);
    }
}
