package Oops.Oops_Encapsulation.bank;

public class BankAccount {
    private final int accountNumber;
    private String accountHolder;
    private double balance;
    protected String accountType;
    public static final String BANK_NAME = "State bank of india";

    protected BankAccount(int accountNumber, String accountHolder, double balance, String accountType){
        this.accountNumber= accountNumber;
        this.accountHolder=accountHolder;
        this.balance= balance;
        this.accountType= accountType;
    }

    protected void updateBalance(double amount) {
        balance += amount;
    }

    public void deposit(double amount){
        if(amount>0) {
            balance += amount;
            System.out.println("deposit successfully.....");
            System.out.println("Current Balance : "+balance);
        }
        else System.out.println("invaild amount ");
    }

    public void withdraw(double amount){
        if(amount>0 && balance>=amount) {
            balance -= amount;
            System.out.println("Withdraw successfully.....");
            System.out.println("Current Balance : "+balance);
        }
        else System.out.println("invaild amount ");
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

   public void display(){
        System.out.println("Account Number : "+accountNumber);
        System.out.println("Account Holder : "+accountHolder);
        System.out.println("Balance        : "+balance);
        System.out.println("Account Type   : "+accountType);
        System.out.println("BANK_NAME      : "+BANK_NAME);
    }
}
