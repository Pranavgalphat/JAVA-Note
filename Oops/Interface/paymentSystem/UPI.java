package Oops.Interface.paymentSystem;

public class UPI implements Payment {
   @Override
   public void pay(double amount){
       System.out.println("Payment through UPI ");
       System.out.println("Amount   : "+amount);
   }
}
