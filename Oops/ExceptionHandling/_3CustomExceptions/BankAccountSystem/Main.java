package Oops.ExceptionHandling._3CustomExceptions.BankAccountSystem;

import java.util.Scanner;

class BankAccount{
    private double balance ;

    BankAccount(double balance){
        this.balance=balance;
    }
    public void  withdraw(double amount) throws InsufficientBalanceException {
        if(amount>balance) {
            throw new InsufficientBalanceException("Insufficient balance! Cannot withdraw ₹" + amount);
        } balance-=amount;
        System.out.println("Withdrawal successful: ₹" + amount);
        System.out.println("Remaining balance: ₹" + balance);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Amount : ");
        double amount = sc.nextDouble();
        System.out.print("Balance : ");
        double balance = sc.nextDouble();
        BankAccount account = new BankAccount(balance);
        try {
            account.withdraw(amount);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Transaction completed");
    }
}
