package Oops.Oops_basic;

import java.util.Scanner;

public class _8_BankAccount {

    public static class BankAccount{
        String accountHolder;
        int accountNumber;
        double balance;

        BankAccount(String name, int accNo, Double balance){
            this.accountHolder =name;
            this.accountNumber = accNo;
            this .balance= balance;
        }

         public void deposit(double amount){
             if (amount <= 0) {
                 System.out.println("Invalid deposit amount.");
             }
             else {
                 balance += amount;
                 System.out.println("₹" + amount + " deposited successfully.");
             }
         }

        public void withdrawn(double amount) {

            if (amount <= 0) {
                System.out.println("Invalid amount.");
            }
            else if (amount > balance) {
                System.out.println("Insufficient balance.");
            }
            else {
                balance -= amount;
                System.out.println("₹" + amount + " withdrawn successfully.");
            }
        }
        // Display Method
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
        System.out.print("Enter Account Holder : ");
        String name = sc.nextLine();
        System.out.print("Enter your Account Number : ");
        int accNo = sc.nextInt();
        System.out.print("Enter Initial Balance : ");
        double balance = sc.nextDouble();
        // Create Object
        BankAccount account = new BankAccount(name, accNo, balance);
        account.display();

        System.out.print("Enter amount to deposit: ");
        double amount =sc.nextDouble();
        account.deposit(amount);
        account.display();

        System.out.print("\nEnter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
        account.withdrawn(withdrawAmount);
        account.display();

        sc.close();
    }
}
