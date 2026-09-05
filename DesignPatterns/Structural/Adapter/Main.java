package DesignPatterns.Structural.Adapter;

public class Main {
    public static void main(String[] args){
        // use Razorpay via adapter
        RazorpaySDK razorpaySDK = new RazorpaySDK();
        PaymentProcessor razorpayAdapter = new RazorpayAdapter(razorpaySDK);

        OrderService razorpayOrder = new OrderService(razorpayAdapter);
        razorpayOrder.placeOrder("INR", 500.0);

        // Use Stripe via adapter
        StripeSDK stripeSDK = new StripeSDK();
        PaymentProcessor stripeAdapter = new StripeAdapter(stripeSDK);

        OrderService stripeOrder = new OrderService(stripeAdapter);
        stripeOrder.placeOrder("USD", 20.0);
    }
}
