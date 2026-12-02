package Oops.Access_modifier.bankSystem.bank;

public class Bankaccount {
    private double balance ;
    int accountNumber ;
    protected String accountType ;
    public String bankName ;

   public Bankaccount( double balance,int accountNumber ,String accountType ,String bankName ){
        this.balance=balance;
        this.accountNumber=accountNumber;
        this.accountType=accountType;
        this.bankName=bankName;
    }

    public double getBalance() {
        return balance;
    }
    public int getAccountNumber() {
        return accountNumber;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

     public void display(){
        System.out.println("Balance        : "+balance);
        System.out.println("Account Number : "+accountNumber);
        System.out.println("Account Types  : "+accountType);
        System.out.println("Bank Name      : "+bankName);
    }
}
