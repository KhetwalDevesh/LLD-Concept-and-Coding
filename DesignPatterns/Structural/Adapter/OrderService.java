package DesignPatterns.Structural.Adapter;

// Client - only knows about PaymentProcessor
public class OrderService {
    private PaymentProcessor processor;
    public OrderService(PaymentProcessor processor){
        this.processor = processor;
    }

    public void placeOrder(String currency, double amount){
        System.out.println("Placing Order...");
        processor.processPayment(currency, amount);  // calls adapter
        System.out.println("Order placed!\n");
    }
}
