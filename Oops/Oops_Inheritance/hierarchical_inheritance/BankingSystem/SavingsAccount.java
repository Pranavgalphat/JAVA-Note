package Oops.Oops_Inheritance.hierarchical_inheritance.BankingSystem;

public class SavingsAccount extends BankAccount {
    double interestRate;
    double interest;

    SavingsAccount(String accountHolder,int accountNumber,double balancedouble, double interestRate){
        super(accountHolder,accountNumber,balancedouble);
        this.interestRate=interestRate;
    }
    void Interest(double interestRate){
        interest = (balance * interestRate) / 100;
    }
    @Override
    void displayBankAccount(){
        super.displayBankAccount();
        System.out.println("interestRate  : "+interestRate);
        System.out.println("INTEREST      : "+interest);
    }
}
