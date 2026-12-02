package Oops.Access_modifier.bankSystem.customer;

import Oops.Access_modifier.bankSystem.bank.Bankaccount;

public class SavingsAccount extends Bankaccount {

    public SavingsAccount( double balance,int accountNumber ,String accountType ,String bankName ){
        super(balance,accountNumber,accountType,bankName);
    }

    @Override
    public void display(){
        super.display();
        System.out.println("Balance        : "+getBalance());
        System.out.println("Account Number : "+getAccountNumber());
        System.out.println("Account Types  : "+accountType);
        System.out.println("Bank Name      : "+bankName);
    }
}
