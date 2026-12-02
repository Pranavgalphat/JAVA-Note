package Oops.AbstractClass.PaymentSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Payer : ");
        String name = sc.nextLine();
        System.out.print("Amount      : ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter UPI Id : ");
        String upi = sc.nextLine();
        System.out.print("Enter Card Number : ");
        String card = sc.nextLine();
        Payment pay1 = new UPIPayment(name,amount,upi);
        pay1.pay();
        pay1.paymentDetails();
        Payment pay2 = new CardPayment(name,amount,card);
        pay2.pay();
        pay2.paymentDetails();
    }
}
