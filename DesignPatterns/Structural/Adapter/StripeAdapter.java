package DesignPatterns.Structural.Adapter;

public class StripeAdapter implements PaymentProcessor {
    private StripeSDK stripe;
    public StripeAdapter(StripeSDK stripe){
        this.stripe = stripe;
    }

    @Override
    public void processPayment(String currency, double amount){
        long amountInCents = (long)(amount*100);     // convert dollars -> cents
        stripe.charge(currency, amountInCents);
    }
}
