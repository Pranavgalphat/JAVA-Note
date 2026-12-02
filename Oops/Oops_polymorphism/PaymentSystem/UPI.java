package Oops.Oops_polymorphism.PaymentSystem;

public class UPI extends Payment{
    String upiId;
    String Paymentvia;
    UPI(String payerName, double amount,String upiId,String Paymentvia){
        super(payerName, amount);
        this.upiId =upiId;
        this.Paymentvia=Paymentvia;
    }
    @Override
    void pay(){
        super.pay();
        System.out.println("-----------Payment Details--------------");
        System.out.println("NAME        : "+ payerName);
        System.out.println("AMOUNT      : "+amount);
        System.out.println("UPI ID      : "+upiId);
        System.out.println("Payment via : " +Paymentvia);
    }
}
