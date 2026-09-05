package CarRentalSystem.payment;

public class PaypalPaymentProcessor implements PaymentProcessor {
    @Override
    public boolean processPayment(double amount){
        // Process paypal payment
        return true;
    }
}
