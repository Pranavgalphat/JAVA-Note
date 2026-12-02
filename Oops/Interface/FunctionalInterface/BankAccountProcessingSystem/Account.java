package Oops.Interface.FunctionalInterface.BankAccountProcessingSystem;

public class Account {
    private String holderName;
    private double balance;
    private String accountType;

   public Account(String holderName,double balance,String accountType){
       this.holderName= holderName;
       this.balance=balance;
       this.accountType=accountType;
   }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public String getHolderName() {
        return holderName;
    }

}
