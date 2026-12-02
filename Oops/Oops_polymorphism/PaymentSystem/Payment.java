package Oops.Oops_polymorphism.PaymentSystem;

public class Payment {
    String payerName;
    double amount;
    Payment(String payerName,double amount){
        this.payerName = payerName;
        this.amount = amount;
    }
    void pay(){
        System.out.println("Generic payment processing....");
    }
    void pay(double amount) {
        System.out.println("Payment amount: ₹" + amount);
    }

    void pay(double amount, String currency) {
        System.out.println("Payment amount: " + currency + amount);
    }

    void pay(double amount, String currency, String description) {
        System.out.println("Payment amount: " + currency + amount);
        System.out.println("Description: " + description);
    }
}
