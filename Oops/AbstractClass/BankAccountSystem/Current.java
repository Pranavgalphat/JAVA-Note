package Oops.AbstractClass.BankAccountSystem;

public class Current extends Account{
    public Current(String accountHolder, double balance){
        super(accountHolder,balance);
    }
    @Override
    void calculateInterest() {
        double interest = getBalance()*(0.02);
        System.out.println("Interest : "+interest);
    }
}
