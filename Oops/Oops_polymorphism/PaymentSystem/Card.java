package Oops.Oops_polymorphism.PaymentSystem;

public class Card extends Payment {
    String cardNumber;
    String bankName;

    Card(String payerName, double amount, String cardNumber, String bankName){
        super(payerName,amount);
        this.cardNumber=cardNumber;
        this.bankName=bankName;
    }
    @Override
     void pay(){
        super.pay();
        System.out.println("CardNumber  : "+cardNumber);
        System.out.println("BankName    : "+bankName);
    }
}
