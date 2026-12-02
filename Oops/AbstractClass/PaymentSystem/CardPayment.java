package Oops.AbstractClass.PaymentSystem;

public class CardPayment extends Payment {
    private String cardNumber;

    public String getCardNumber(){
        return cardNumber;
    }

    public CardPayment(String payerName,double amount,String cardNumber){
        super(payerName,amount);
        this.cardNumber=cardNumber;
    }

    @Override
    void pay() {
        System.out.println("Payment through Card ...");
        System.out.println("Card Number : "+getCardNumber());
    }
}
