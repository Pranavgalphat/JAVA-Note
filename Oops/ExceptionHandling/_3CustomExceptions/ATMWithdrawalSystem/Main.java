package Oops.ExceptionHandling._3CustomExceptions.ATMWithdrawalSystem;

import java.util.Scanner;

class ATM {
    private int amount ;

    public ATM(int amount) {
        this.amount= amount;
    }

    public void withdraw(double amount) throws DailyLimitExceededException {
        if(amount>10000) {
            throw new DailyLimitExceededException("withdrawal amount exceeds the daily limit");
        }else System.out.println("Withdrawal successful: ₹" + amount);
    }
}
public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter withdrawal amount : ");
       int amount = sc.nextInt();
       ATM atm = new ATM(amount);
      try {
          atm.withdraw(amount);
      } catch (DailyLimitExceededException e) {
          System.out.println(e.getMessage());
      }
       System.out.println("ATM session completed");
   }
}
