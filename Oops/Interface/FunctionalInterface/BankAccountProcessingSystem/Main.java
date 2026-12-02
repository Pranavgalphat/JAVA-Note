package Oops.Interface.FunctionalInterface.BankAccountProcessingSystem;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        ArrayList<Account> acc = new ArrayList<>(6);
        acc.add(new Account("Pranav " ,75000     , "Savings"));
        acc.add(new Account("Rahul "   ,30000     , "Current"));
        acc.add(new Account("Aman"     ,   120000 , "Savings"));
        acc.add(new Account("Neha"     ,   15000  , "Savings"));
        acc.add(new Account("Riya"     ,   80000  , "Current"));
        acc.add(new Account("Karan"    , 5000     , "Savings"));

        Predicate<Account> highBalance = (Account)-> Account.getBalance() >= 50000;
        Predicate<Account> savings = (Account )->Account.getAccountType().equals("Savings")  ;
        Predicate<Account> highandsaving = highBalance.and(savings);

        Consumer<Account> AccountDetails = (Account) -> {
            System.out.println("Name    : "+Account.getHolderName());
            System.out.println("Balance : "+Account.getBalance());
            System.out.println("Type    : "+Account.getAccountType());
            System.out.println("------------------------------------------");
        };
        Function<Account,Double> interest= (Account)-> {
           String Accounttype = Account.getAccountType();
            if(Accounttype.equals("Savings")) return Account.getBalance()*0.05;
            else return Account.getBalance()*0.02;
        };

        Function<Account,Double> FinalBalance = (Account)-> Account.getBalance()+interest.apply(Account);
        Function<Account, Double> Balance = (Account)-> Account.getBalance();
        Function<Double, Double> bonus =(balance)-> balance+1000;
        Function<Account, Double> balancebonus = Balance.andThen(bonus);

        Supplier<String> text = ()-> "Bank account processing completed!";

        System.out.println("===== HIGH BALANCE ACCOUNTS =====");
        System.out.println();
        for (Account Account : acc){
            if(highBalance.test(Account)){
               AccountDetails.accept(Account);
            }
        }

        System.out.println("===== SAVINGS + HIGH BALANCE =====");
        System.out.println();
        for (Account Account : acc){
            if(highandsaving.test(Account)){
                AccountDetails.accept(Account);
            }
        }

        System.out.println("===== INTEREST =====");
        System.out.println();
        for (Account Account : acc){
            AccountDetails.accept(Account);
            System.out.println("Interest  : "+interest.apply(Account));
            System.out.println("------------------------------------------");
        }

        System.out.println("===== FINAL BALANCE =====");
        System.out.println();
        for (Account Account : acc){
            AccountDetails.accept(Account);
            System.out.println("FINAL BALANCE : "+FinalBalance.apply(Account));
            System.out.println("------------------------------------------");
        }

        System.out.println("===== FUNCTION CHAINING =====");
        System.out.println();
        for (Account Account : acc){
            AccountDetails.accept(Account);
            System.out.println("Bonus Balance : "+balancebonus.apply(Account));
            System.out.println("------------------------------------------");
        }

        System.out.println(text.get());
    }
}
