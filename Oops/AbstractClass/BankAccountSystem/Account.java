package Oops.AbstractClass.BankAccountSystem;

public abstract class Account {
    private String accountHolder;
    private double balance;

    public Account(String accountHolder, double balance){
        this.accountHolder=accountHolder;
        this.balance= balance;
    }

    public String getAccountHolder(){
        return accountHolder;
    }
    public double getBalance(){
        return balance;
    }

    abstract void calculateInterest();
    void deposit(double amount){
        if(amount>0){
            balance +=amount;
            System.out.println("Deposit Successfully...");
            System.out.println("Current Balance : "+balance);
        } else System.out.println("Invalid Amount...");
    }
    void withdraw(double amount){
        if(amount>0 && balance>=amount){
            balance -=amount;
            System.out.println("Withdraw Successfully...");
            System.out.println("Current Balance : "+balance);
        } else System.out.println("Invalid Amount...");
    }

    void displayDetail(){
        System.out.println("Name : "+accountHolder);
        System.out.println("Balance : "+balance);
    }
}
