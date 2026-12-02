package Oops.Interface.paymentSystem;

public class CreditCard implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Payment through Credit Card ");
        System.out.println("Amount   : "+amount);
    }
}
