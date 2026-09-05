package DesignPatterns.Structural.Adapter;

// Adaptee 1 - existing Razorpay (incompatible interface)
public class RazorpaySDK {
    public void makePayment(double amountInPaise, String currencyCode){
        System.out.println("Razorpay: paid " + amountInPaise + " paise in " + currencyCode);
    }
}
