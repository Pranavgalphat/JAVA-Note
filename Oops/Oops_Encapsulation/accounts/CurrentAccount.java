package Oops.Oops_Encapsulation.accounts;

import Oops.Oops_Encapsulation.bank.BankAccount;

public class CurrentAccount extends BankAccount {
    private double overdraftLimit;
   public CurrentAccount(int accountNumber ,String accountHolder,double balance,String accountType,double overdraftLimit){
        super( accountNumber,accountHolder,balance,accountType);
        this.overdraftLimit=overdraftLimit;
    }
    public double getoverdraftLimit(){
        return overdraftLimit;
    }
    @Override
    public void withdraw(double amount) {

        if (amount > 0 && amount <= getBalance() + overdraftLimit) {

            updateBalance(-amount);

            System.out.println("Withdraw successfully.....");
            System.out.println("Current Balance : " + getBalance());

        } else {
            System.out.println("Invalid amount");
        }
    }
}