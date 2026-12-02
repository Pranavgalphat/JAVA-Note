package Oops.Oops_Inheritance.hierarchical_inheritance.BankingSystem;

public class CurrentAccount extends BankAccount{
    double overdraftLimit;

    CurrentAccount(String accountHolder,int accountNumber,double balancedouble,double overdraftLimit){
        super(accountHolder,accountNumber,balancedouble);
        this.overdraftLimit=overdraftLimit;
    }
    @Override
    void displayBankAccount(){
        super.displayBankAccount();
        System.out.println("OVERDRAFT LIMIT  : "+overdraftLimit);
    }
}
