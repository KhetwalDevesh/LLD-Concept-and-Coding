package DesignPatterns.Structural.Adapter;

// Target Interface - what client expects
public interface PaymentProcessor {
    void processPayment(String currency, double amount);
}
