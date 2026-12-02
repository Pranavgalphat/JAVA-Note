package Oops.Oops_Encapsulation.accounts;

import Oops.Oops_Encapsulation.bank.BankAccount;

public class SavingsAccount extends BankAccount {
    private double interestRate;
    protected double interest;
    public SavingsAccount(int accountNumber ,String accountHolder,double balance,String accountType,double interestRate){
        super( accountNumber,accountHolder,balance,accountType);
        this.interestRate=interestRate;
    }
    public void interest(double interestRate){
        interest = (getBalance()* interestRate) / 100;
        System.out.println("INTEREST : "+ interest);
    }
    @Override
    public void display(){
            super.display();
        System.out.println("INTEREST RATE  : "+ interestRate);
        System.out.println("INTEREST       : "+ interest);
    }
}
