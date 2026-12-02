package Oops.AbstractClass.PaymentSystem;

public abstract class Payment {
    private String payerName;
    private double amount;

    public double getAmount(){
        return amount;
    }
   protected Payment(String payerName,double amount){
        this.payerName = payerName;
        this.amount = amount;
    }
    public String getPayerName(){
        return payerName;
    }
    abstract void pay();
    void paymentDetails(){
        System.out.println("Payer Name : "+ getPayerName());
        System.out.println("Amount     : "+ amount);
    }
}