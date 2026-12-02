package Oops.Access_modifier.bankSystem.customer;

import Oops.Access_modifier.bankSystem.bank.Bankaccount;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Balance        : ");
        double balance =sc.nextDouble();
        System.out.print("Account Number : ");
       int accountNumber = sc.nextInt();
       sc.nextLine();
        System.out.print("Account Types  : ");
       String accountType =sc.nextLine();
        System.out.print("Bank Name      : ");
        String bankName = sc.nextLine();

        SavingsAccount account = new SavingsAccount(balance,accountNumber,accountType,bankName);
        account.display();

    }
}
