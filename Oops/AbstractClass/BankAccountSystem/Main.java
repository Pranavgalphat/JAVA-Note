package Oops.AbstractClass.BankAccountSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("AccountHolder    : ");
        String name = sc.nextLine();
        System.out.print("Balance          : ");
        double balance = sc.nextDouble();
        Account acc1 = new Savings(name,balance);
        acc1.displayDetail();
        System.out.print("Disposite Amount : ");
        double AccountDisposite1  = sc.nextDouble();
        acc1.deposit(AccountDisposite1);
        System.out.print("Withdraw Amount  : ");
        double AccountWithdraw1 = sc.nextDouble();
        acc1.withdraw(AccountWithdraw1);
        acc1.calculateInterest();

        Account acc2 = new Current(name,balance);
        acc2.displayDetail();
        System.out.print("Disposite Amount : ");
        double AccountDisposite2  = sc.nextDouble();
        acc2.deposit(AccountDisposite2);
        System.out.print("Withdraw Amount  : ");
        double AccountWithdraw2 = sc.nextDouble();
        acc2.withdraw(AccountWithdraw2);
        acc2.calculateInterest();
    }
}
