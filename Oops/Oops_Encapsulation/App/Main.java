package Oops.Oops_Encapsulation.App;

import Oops.Oops_Encapsulation.accounts.CurrentAccount;
import Oops.Oops_Encapsulation.accounts.SavingsAccount;
import Oops.Oops_Encapsulation.bank.BankAccount;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Account Number   : ");
        int accountNumber = sc.nextInt();
        sc.nextLine();
        System.out.print("Account Holder : ");
        String accountHolder = sc.nextLine();
        System.out.print("Balance        : ");
        double balance =sc.nextDouble();
        sc.nextLine();
        System.out.print("Account Types  : ");
        String accountType =sc.nextLine();
        System.out.print("InterestRate   : ");
        double interestRate = sc.nextDouble();
        System.out.print("OverdraftLimit : ");
        double overdraftLimit = sc.nextDouble();
        System.out.print("Deposite Amount : ");
        double amount1 = sc.nextDouble();
        System.out.print("Withdraw Amount : ");
        double amount2 = sc.nextDouble();

        BankAccount account1 = new SavingsAccount(accountNumber,accountHolder,balance,accountType,interestRate);
        ((SavingsAccount) account1).interest(interestRate);
        account1.deposit(amount1);
        account1.withdraw(amount2);
        account1.display();
        BankAccount account2 = new CurrentAccount(accountNumber,accountHolder,balance,accountType,overdraftLimit);
        account2.withdraw(amount2);
        account2.display();

    }
}