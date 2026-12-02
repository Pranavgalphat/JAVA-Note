package Oops.Oops_Inheritance.hierarchical_inheritance.BankingSystem;

public class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;

    BankAccount(String accountHolder,int accountNumber,double balance){
        this.accountHolder=accountHolder;
        this.accountNumber=accountNumber;
        this.balance=balance;
    }

    void  deposit(double amount){
        if(amount>0) {
            balance += amount;
            System.out.println("deposit successfully...");
        }
        else System.out.println("invaild amount ");
        System.out.println("Current balance : "+balance);
    }

    void withdraw(double amount){
        if(amount>0 && amount<balance) {
            balance -= amount;
            System.out.println(" withdraw successfully...");
        }
        else System.out.println("invaild amount ");
        System.out.println("Current balance : "+balance);
    }

    void displayBankAccount(){
        System.out.println("------------BankAccount Details-------------");
        System.out.println("Account Holder : "+accountHolder);
        System.out.println("Account Number : "+accountNumber);
        System.out.println("Account Balance : "+balance);
        System.out.println("--------------------------------------------");
    }
}
