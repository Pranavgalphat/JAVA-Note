package Oops.Interface.paymentSystem;

public class Cash implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Payment through Cash ");
        System.out.println("Amount   : "+amount);
    }
}
