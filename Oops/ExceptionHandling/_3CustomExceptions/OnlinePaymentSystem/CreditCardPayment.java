package Oops.ExceptionHandling._3CustomExceptions.OnlinePaymentSystem;

public class CreditCardPayment extends Payment {
    @Override
    public void processPayment(double amount) throws PaymentFailedException {
        if(amount<=0){
            throw new PaymentFailedException("Invalid payment amount.....");
        }else System.out.println("Credit card payment successful: ₹"+amount);
    }
}
