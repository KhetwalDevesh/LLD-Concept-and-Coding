package DesignPatterns.Behavioral.strategy.strategies;

public class UPIPaymentStrategy implements PaymentStrategy {
    private String upiId;

    public UPIPaymentStrategy(String upiId){
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount){
        System.out.println("Paid Rs." + amount + " via UPI - " + upiId);
    }
}
