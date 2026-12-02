package Oops.Oops_Inheritance.hierarchical_inheritance.BankingSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("BankAccount Details CurrentAccount");

        System.out.println("------------CurrentAccount BankAccount Details CurrentAccount-------------");
        System.out.print("Account Holder : ");
        String accountHolder1 = sc.nextLine();
        System.out.print("Account Number : ");
        int accountNumber1 = sc.nextInt();
        System.out.print("Account Balance : ");
        double balance1 = sc.nextDouble();
        System.out.print("Deposit Amount  : ");
        double depositamount = sc.nextDouble();
        System.out.print("Withdraw Amount  : ");
        double withdrawamount = sc.nextDouble();
        System.out.print("OVERDRAFT LIMIT : ");
        double overdraftLimit = sc.nextDouble();
        System.out.print("InterestRate : ");
        double interestRate = sc.nextDouble();

        BankAccount account1 = new CurrentAccount( accountHolder1,accountNumber1,balance1,overdraftLimit);
        account1.displayBankAccount();
        account1.deposit(depositamount);
        account1.displayBankAccount();
        account1.withdraw(withdrawamount);
        account1.displayBankAccount();

        BankAccount account2 = new SavingsAccount( accountHolder1,accountNumber1,balance1,interestRate);
        account2.displayBankAccount();
        ((SavingsAccount) account2).Interest(interestRate);
        account2.deposit(depositamount);
        account2.displayBankAccount();
        account2.withdraw(withdrawamount);
        account2.displayBankAccount();
    }
}
