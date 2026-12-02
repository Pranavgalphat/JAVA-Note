package Oops.AbstractClass.PaymentSystem;

public class UPIPayment extends Payment{
    private String upiId;

    public String getUpiId(){
       return upiId;
    }
     public UPIPayment(String payerName,double amount,String upiId){
        super(payerName,amount);
        this.upiId=upiId;
    }
    @Override
    void pay() {
        System.out.println("Payment through UPI...");
        System.out.println("UPI ID : "+getUpiId());
    }
}