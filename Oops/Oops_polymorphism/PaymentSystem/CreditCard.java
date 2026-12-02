package Oops.Oops_polymorphism.PaymentSystem;

public class CreditCard extends Card {
    double creditLimit;

    CreditCard(String payerName,double amount,String cardNumber,String bankName,double creditLimit){
        super(payerName,amount,cardNumber,bankName);
        this.creditLimit = creditLimit;
    }
    @Override
    void pay(){
        super.pay();
        System.out.println("CreditLimit : "+creditLimit);
    }
}
