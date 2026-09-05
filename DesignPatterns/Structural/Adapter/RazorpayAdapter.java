package DesignPatterns.Structural.Adapter;

// Adapter 1 - wraps Razorpay to match Target Interface
public class RazorpayAdapter implements PaymentProcessor {
    private RazorpaySDK razorpay;
    public RazorpayAdapter(RazorpaySDK razorpay){
        this.razorpay = razorpay;
    }
    @Override
    public void processPayment(String currency, double amount){
        double amountInPaise = amount*100;   // convert rupees -> paise
        razorpay.makePayment(amountInPaise, currency);
    }
}
