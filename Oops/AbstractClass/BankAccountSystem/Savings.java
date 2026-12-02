package Oops.AbstractClass.BankAccountSystem;

public class Savings extends Account {
     public Savings(String accountHolder, double balance){
         super(accountHolder,balance);
     }

    @Override
    void calculateInterest() {
         double interest = getBalance()*(0.05);
        System.out.println("Interest : "+interest);
    }
}