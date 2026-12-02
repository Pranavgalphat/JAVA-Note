package practice;

import java.util.Scanner;

public class bankaccount {
    public static class Bankaccount {
        String accountHolder;
        int accountNumber;
        double balance;

        Bankaccount(String Holder, int Number, double balance) {
            this.accountHolder = Holder;
            this.accountNumber = Number;
            this.balance = balance;
        }

        public void deposite(double amount){
            balance+=amount;
            System.out.println("₹" + amount + " deposited successfully.");
        }

        public void  withdrawn (double amount){
            balance-=amount;
            System.out.println("₹" + amount + "  Withdrawn successfully.");
        }

        public void display() {
            System.out.println("\n----------- Account Details -----------");
            System.out.println("Account Holder : " + accountHolder);
            System.out.println("Account Number : " + accountNumber);
            System.out.println("Balance        : ₹" + balance);
            System.out.println("---------------------------------------");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter Account Holder : ");
        String Holder= sc.nextLine();
        System.out.print("Enter Account Number : ");
        int  Number = sc.nextInt();
        System.out.print("Enter Initial Balance : ");
        double balance = sc.nextDouble();

        Bankaccount account = new Bankaccount(Holder, Number,balance );
        account.display();

        System.out.print("Enter amount to deposit: ");
        double amount =sc.nextDouble();
        account.deposite(amount);
        account.display();

        System.out.print("Enter amount to  withdrawn : ");
        double  withdrawnamount =sc.nextDouble();
        account.withdrawn( withdrawnamount);
        account.display();

    }
}
