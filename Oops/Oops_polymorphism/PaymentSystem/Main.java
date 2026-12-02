package Oops.Oops_polymorphism.PaymentSystem;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("-----------Payment Details--------------");
       System.out.print("NAME        : ");
       String payerName =sc.nextLine();
       System.out.print("AMOUNT      : ");
       double amount = sc.nextDouble();
       sc.nextLine();
       System.out.print("UPI ID      : ");
       String upiId =sc.nextLine();
       System.out.print("Payment via : ");
       String Paymentvia = sc.nextLine();
       System.out.print("CardNumber  : ");
       String cardNumber = sc.nextLine();
       System.out.print("BankName    : ");
       String bankName = sc.nextLine();
       System.out.print("CreditLimit : ");
       double creditLimit = sc.nextDouble();

       Payment pay1 = new UPI(payerName,amount,upiId,Paymentvia);
       pay1.pay();
       System.out.println("------------------------------------------");
       Payment pay2=new Card(payerName,amount,cardNumber,bankName);
       pay2.pay();
       System.out.println("-------------------------------------------");
       Payment pay3 =new CreditCard(payerName,amount,cardNumber,bankName,creditLimit);
       pay3.pay();
       System.out.println("-------------------------------------------");

       Payment p = new Payment("pranav",5000);

       p.pay(5000);
       p.pay(50000, "₹");
       p.pay(7000, "$", "Online purchase");
    }
}
