package DesignPatterns.Structural.facade;

public class PaymentService {
    public boolean process(double amount){
        System.out.println("[Payment] Processing Rs." + amount);
        return true;
    }
}
