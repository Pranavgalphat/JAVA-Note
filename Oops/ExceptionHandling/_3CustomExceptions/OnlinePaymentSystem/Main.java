package Oops.ExceptionHandling._3CustomExceptions.OnlinePaymentSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Amount : ");
        double amount = sc.nextDouble();
        CreditCardPayment card = new CreditCardPayment();
        try {
            card.processPayment(amount);
        } catch (PaymentFailedException e) {
            throw new RuntimeException(e.getMessage());
        }
        System.out.println("Payment process completed");
    }
}
