package DesignPatterns.Structural.Adapter;

public class StripeSDK {
    public void charge(String curr, long amountInCents){
        System.out.println("Stripe: charged " + amountInCents + " cents in " + curr);
    }
}
