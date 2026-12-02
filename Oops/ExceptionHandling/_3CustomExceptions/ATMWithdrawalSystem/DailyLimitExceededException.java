package Oops.ExceptionHandling._3CustomExceptions.ATMWithdrawalSystem;

public class DailyLimitExceededException extends Exception{
    public DailyLimitExceededException(String message){super(message);}
}
